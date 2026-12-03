// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.StringTokenizer;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class d52 extends l22 {
    public byte J;
    public final r42 K;
    public final r42 L;
    public final v42 M;
    public final v42 N;
    public final mg4 O;
    public final c52 P;
    public final z32 Q;
    public final ira R;
    public final ira S;
    public final mk4 T;
    public AnimatorSet U;
    public final mn4 V;
    public boolean W;
    public final q42 a0;
    public float b0;
    public boolean c0;
    public File d0;
    public boolean e0;
    public t42 f0;
    public final HashMap g0;
    public final ArrayList h0;
    public final HashMap i0;
    public boolean j0;
    public int k0;
    public boolean l0;
    public final boolean m0;
    public boolean n0;
    public int o0;
    public int p0;
    public boolean q0;
    public boolean r0;
    public final ik s0;
    public ValueAnimator t0;
    public boolean u0;

    public d52(int i, x22 x22Var, stb stbVar, Context context) {
        super(x22Var, stbVar, context);
        Cursor cursor;
        final byte b = 0;
        this.e0 = false;
        this.g0 = new HashMap();
        this.h0 = new ArrayList();
        this.i0 = new HashMap();
        this.k0 = -1;
        this.o0 = -1;
        byte b2 = 3;
        this.s0 = new ik(this, b2);
        v42 v42Var = new v42(this, context);
        this.M = v42Var;
        final byte b3 = 1;
        this.m0 = i == 1;
        byte b4 = 2;
        boolean z = i == 2;
        this.r0 = z;
        this.q0 = mka.H0;
        try {
            if (z) {
                try {
                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "duration", "_size", "mime_type"}, "is_music != 0", null, "date_added DESC");
                    while (query.moveToNext()) {
                        try {
                            File file = new File(query.getString(1));
                            long j = query.getLong(2);
                            long j2 = query.getLong(b2);
                            String string = query.getString(4);
                            cursor = query;
                            if (j <= ah7.s1(ygc.t0).n4.c1.f() * 1000) {
                                try {
                                    if (j2 <= ah7.s1(ygc.t0).n4.b1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        w42 w42Var = new w42();
                                        w42Var.b = file.getName();
                                        w42Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        w42Var.d = split.length > 1 ? split[split.length - 1] : "?";
                                        w42Var.c = pl.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            w42Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.M.h).add(w42Var);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    Throwable th2 = th;
                                    if (cursor == null) {
                                        throw th2;
                                    }
                                    try {
                                        cursor.close();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                        throw th2;
                                    }
                                }
                            }
                            query = cursor;
                            b2 = 3;
                        } catch (Throwable th4) {
                            th = th4;
                            cursor = query;
                        }
                    }
                    query.close();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) v42Var.h, new n42(this, (byte) 1));
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        this.n0 = false;
        if (!this.e0) {
            this.e0 = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
            intentFilter.addAction("android.intent.action.MEDIA_CHECKING");
            intentFilter.addAction("android.intent.action.MEDIA_EJECT");
            intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
            intentFilter.addAction("android.intent.action.MEDIA_NOFS");
            intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
            intentFilter.addAction("android.intent.action.MEDIA_SHARED");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTABLE");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
            intentFilter.addDataScheme("file");
            if (Build.VERSION.SDK_INT >= 33) {
                a.b.registerReceiver(this.s0, intentFilter, 4);
            } else {
                a.b.registerReceiver(this.s0, intentFilter);
            }
        }
        hra C = this.d.h2.C();
        ira a = C.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new p20(this, b4);
        this.R = a;
        a.setSearchFieldHint(qf6.M0(2131745548, null));
        a.setContentDescription(qf6.M0(2131745548, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = wtb.j5;
        uub.X(searchField, i2, stbVar);
        uub.v(searchField, i2, stbVar);
        uub.D(searchField, wtb.Me, stbVar);
        ira a2 = C.a(6, this.q0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        this.S = a2;
        a2.setContentDescription(qf6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        mn4 mn4Var = new mn4(context, stbVar);
        this.V = mn4Var;
        addView(mn4Var);
        q42 q42Var = new q42(this, context, mn4Var, stbVar);
        this.a0 = q42Var;
        addView(q42Var, sye.c(-1.0f, -1));
        q42Var.setVisibility(8);
        q42Var.setOnTouchListener(new e12((byte) 1));
        r42 r42Var = new r42(this, context, stbVar, (byte) 0);
        this.L = r42Var;
        r42Var.setSectionsType(2);
        r42Var.setVerticalScrollBarEnabled(false);
        mg4 mg4Var = new mg4(pl.M(56.0f), 0, r42Var);
        this.O = mg4Var;
        r42Var.setLayoutManager(mg4Var);
        r42Var.setClipToPadding(false);
        v42 v42Var2 = new v42(this, context);
        this.N = v42Var2;
        r42Var.setAdapter(v42Var2);
        addView(r42Var, sye.c(-1.0f, -1));
        r42Var.setVisibility(8);
        r42 r42Var2 = new r42(this, context, stbVar, (byte) 1);
        this.K = r42Var2;
        r42Var2.y1();
        setBlur3Capture(r42Var2);
        this.r = true;
        this.n = true;
        r42Var2.setSectionsType(2);
        r42Var2.setVerticalScrollBarEnabled(false);
        z32 z32Var = new z32(this, pl.M(56.0f) + this.d.T.c, r42Var2, b3);
        this.Q = z32Var;
        r42Var2.setLayoutManager(z32Var);
        r42Var2.setClipToPadding(false);
        r42Var2.setAdapter(this.M);
        addView(r42Var2, sye.c(-1.0f, -1));
        this.P = new c52(this, context);
        r42Var2.setOnScrollListener(new y(this, (byte) 20));
        r42Var2.setOnItemClickListener(new ac9(this) { // from class: m42
            public final /* synthetic */ d52 b;

            {
                this.b = this;
            }

            @Override // ac9
            public final void c(int i3, View view) {
                byte b5 = b;
                d52 d52Var = this.b;
                switch (b5) {
                    case 0:
                        d52Var.e0(i3, view);
                        break;
                    default:
                        mk4 mk4Var = d52Var.T;
                        mk4Var.M0(true);
                        c52 c52Var = d52Var.P;
                        ArrayList arrayList = mk4Var.f3;
                        kk4 kk4Var = arrayList.isEmpty() ? mk4.k3[i3] : (kk4) arrayList.get(i3);
                        x22 x22Var2 = c52Var.Y.d;
                        ArrayList arrayList2 = c52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (kk4Var.b((kk4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(kk4Var);
                        x22Var2.h2.setSearchFilter(kk4Var);
                        x22Var2.h2.setSearchFieldText("");
                        c52Var.a0(null, null, true);
                        break;
                }
            }
        });
        r42Var2.setOnItemLongClickListener(new se1((Object) this, (byte) 16));
        mk4 mk4Var = new mk4(context, stbVar);
        this.T = mk4Var;
        mk4Var.setOnItemClickListener(new ac9(this) { // from class: m42
            public final /* synthetic */ d52 b;

            {
                this.b = this;
            }

            @Override // ac9
            public final void c(int i3, View view) {
                byte b5 = b3;
                d52 d52Var = this.b;
                switch (b5) {
                    case 0:
                        d52Var.e0(i3, view);
                        break;
                    default:
                        mk4 mk4Var2 = d52Var.T;
                        mk4Var2.M0(true);
                        c52 c52Var = d52Var.P;
                        ArrayList arrayList = mk4Var2.f3;
                        kk4 kk4Var = arrayList.isEmpty() ? mk4.k3[i3] : (kk4) arrayList.get(i3);
                        x22 x22Var2 = c52Var.Y.d;
                        ArrayList arrayList2 = c52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (kk4Var.b((kk4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(kk4Var);
                        x22Var2.h2.setSearchFilter(kk4Var);
                        x22Var2.h2.setSearchFieldText("");
                        c52Var.a0(null, null, true);
                        break;
                }
            }
        });
        uub.h(wtb.h5, stbVar, mk4Var);
        addView(mk4Var, sye.e(-1, 44, 48));
        mk4Var.setTranslationY(-pl.M(44.0f));
        mk4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        r42 r42Var = this.K;
        View childAt = r42Var.getChildAt(0);
        pd9 H = r42Var.H(childAt);
        int i = -r42Var.getPaddingTop();
        return (H == null || H.b() != 0) ? i : childAt.getTop() + i;
    }

    @Override // l22
    public final void J(int i) {
        if (i == 6) {
            mka.H0 = !mka.H0;
            SharedPreferences.Editor edit = ah7.e1().edit();
            edit.putBoolean("sortFilesByName", mka.H0);
            edit.apply();
            this.q0 = mka.H0;
            v42 v42Var = this.M;
            Collections.sort((ArrayList) v42Var.h, new n42(this, (byte) 1));
            if (this.d0 != null) {
                Collections.sort(v42Var.e, new n42(this, (byte) 0));
            }
            v42Var.f();
            this.S.setIcon(this.q0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        }
    }

    @Override // l22
    public final void N(int i, int i2) {
        int M;
        x22 x22Var = this.d;
        bra braVar = x22Var.h2;
        g22 g22Var = x22Var.y2;
        boolean z = braVar.N || g22Var.R() > pl.M(20.0f);
        x22Var.J = !z;
        if (z || g22Var.R() > pl.M(20.0f)) {
            M = pl.M(56.0f);
        } else {
            M = (x22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pl.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        }
        this.K.x1(0, M + x22Var.T.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.T.getLayoutParams()).topMargin = x22Var.N0() + x22Var.T.c;
    }

    @Override // l22
    public final void O() {
        v42 v42Var = this.M;
        if (v42Var != null) {
            v42Var.f();
        }
        c52 c52Var = this.P;
        if (c52Var != null) {
            c52Var.f();
        }
    }

    @Override // l22
    public final void T(l22 l22Var) {
        this.g0.clear();
        this.i0.clear();
        this.P.S.clear();
        this.h0.clear();
        this.M.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(qf6.M0(2131745369, null));
        this.Q.g1(0, 0);
    }

    @Override // l22
    public final void V() {
        this.K.C0(0);
    }

    @Override // l22
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.g0.size();
        HashMap hashMap = this.i0;
        if ((size == 0 && hashMap.size() == 0) || this.f0 == null || this.W) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((u87) hashMap.get((mj4) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList(this.h0);
        x22 x22Var = this.d;
        CharSequence[] charSequenceArr = {x22Var.j0().getText()};
        final ArrayList Y = iw6.d0(x22Var.N2).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return rj.Y(x22Var.N2, x22Var.k0(), x22Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new qic() { // from class: l42
            @Override // qic
            public final void a(Object obj) {
                d52 d52Var = d52.this;
                d52Var.W = true;
                d52Var.f0.l(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                d52Var.d.W(true);
            }
        }, 0L);
    }

    @Override // l22
    public final boolean Z() {
        return false;
    }

    public final void c0(File file) {
        File[] listFiles = file.listFiles();
        File k = qe4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    w42 w42Var = new w42();
                    w42Var.b = file2.getName();
                    w42Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    w42Var.d = split.length > 1 ? split[split.length - 1] : "?";
                    w42Var.c = pl.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        w42Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.M.h).add(w42Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(qe4.E(file));
        if (file.length() == 0 || mimeTypeFromExtension == null || !hs9.i.contains(mimeTypeFromExtension)) {
            new c41(this.d.b, null).u(qf6.a0("InvalidFormatError", null, 2131748927, new Object[0]), qf6.M0(2131751060, null), null).j();
            return false;
        }
        if (file.length() > ah7.s1(ygc.t0).n4.b1.f()) {
            new c41(this.d.b, null).u(qf6.a0("TooLargeError", null, 2131743679, new Object[0]), qf6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(ah7.s1(ygc.t0).n4.b1.f() / 1024)), null).j();
            return false;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception unused) {
            i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i <= ah7.s1(ygc.t0).n4.c1.f() * 1000) {
            return true;
        }
        new c41(this.d.b, null).u(qf6.a0("TooLongError", null, 2131743678, new Object[0]), qf6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(ah7.s1(ygc.t0).n4.c1.f())), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        int i2;
        sc9 adapter = this.K.getAdapter();
        v42 v42Var = this.M;
        if (adapter == v42Var) {
            O = v42Var.E(i);
        } else {
            c52 c52Var = this.P;
            O = c52Var.O(c52Var.S(i), c52Var.Q(i));
        }
        if (!(O instanceof w42)) {
            h0(view, O);
            return;
        }
        w42 w42Var = (w42) O;
        File file = w42Var.f;
        boolean isExternalStorageManager = Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : false;
        if (!e21.b && (((i2 = w42Var.a) == R.drawable.files_storage || i2 == R.drawable.files_internal) && !isExternalStorageManager)) {
            x22 x22Var = this.d;
            g22 g22Var = x22Var.y2;
            stb stbVar = x22Var.a;
            int i3 = x22Var.N2;
            if (x22Var.L2 == null || x22Var.L0 - x22Var.M0 >= 0) {
                this.f0.z();
                return;
            } else if (ah7.s1(i3).N3() || ah7.s1(i3).n4.r1.f() <= x22Var.M0) {
                zzb.x(null, 2131743678, new c41(g22Var, stbVar), stbVar);
                return;
            } else {
                new c41(g22Var, stbVar).f(ah7.s1(i3).n4.r1.f(), new tr0(x22Var, (byte) 8)).j();
                return;
            }
        }
        if (file != null) {
            if (!file.isDirectory()) {
                h0(view, w42Var);
                return;
            }
            u42 u42Var = new u42();
            View childAt = this.K.getChildAt(0);
            pd9 H = this.K.H(childAt);
            if (H != null) {
                H.b();
                childAt.getTop();
                u42Var.a = this.d0;
                u42Var.b = getHeaderTitle() != null ? getHeaderTitle().toString() : null;
                i0();
                this.M.f.add(u42Var);
                if (!f0(file)) {
                    this.M.f.remove(u42Var);
                    return;
                } else {
                    j0(1);
                    setHeaderTitle(w42Var.b);
                    return;
                }
            }
            return;
        }
        int i4 = w42Var.a;
        if (i4 == R.drawable.files_gallery) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            e eVar = this.d.k1;
            cw1 cw1Var = eVar instanceof cw1 ? (cw1) eVar : null;
            rp rpVar = new rp((byte) 4);
            rpVar.q(jx4.n != null ? jx4.n.d : null, new l32((byte) 5));
            ke8 ke8Var = new ke8(0, (cs6) rpVar.f, hashMap, arrayList, 0, cw1Var != null, cw1Var, false);
            ke8Var.m0 = true;
            ke8Var.t0 = new p17(this, hashMap, arrayList);
            ke8Var.k0(this.k0, false);
            e eVar2 = this.d.k1;
            if (eVar2 != null) {
                eVar2.presentFragment(ke8Var);
            } else {
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(ke8Var);
                }
            }
            this.d.W(true);
            return;
        }
        if (i4 == R.drawable.files_music) {
            t42 t42Var = this.f0;
            if (t42Var != null) {
                t42Var.T();
                return;
            }
            return;
        }
        int topForScroll = getTopForScroll();
        i0();
        u42 u42Var2 = (u42) en4.l(1, this.M.f);
        setHeaderTitle(u42Var2.b);
        File file2 = u42Var2.a;
        if (file2 != null) {
            f0(file2);
        } else {
            g0();
        }
        n0();
        this.Q.g1(0, topForScroll);
        j0(2);
    }

    public final boolean f0(File file) {
        File file2;
        v42 v42Var;
        this.c0 = false;
        boolean canRead = file.canRead();
        r42 r42Var = this.K;
        String str = null;
        v42 v42Var2 = this.M;
        if (!canRead) {
            if ((!file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) && !file.getAbsolutePath().startsWith("/sdcard") && !file.getAbsolutePath().startsWith("/mnt/sdcard")) || Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro")) {
                k0(qf6.M0(2131754706, null));
                return false;
            }
            this.d0 = file;
            v42Var2.e.clear();
            Environment.getExternalStorageState();
            pl.y(r42Var);
            this.j0 = true;
            v42Var2.f();
            return true;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(qf6.M0(2131743517, null));
                return false;
            }
            this.d0 = file;
            ArrayList arrayList = v42Var2.e;
            ArrayList arrayList2 = v42Var2.f;
            ArrayList arrayList3 = v42Var2.e;
            arrayList.clear();
            File k = qe4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    v42Var = v42Var2;
                } else {
                    w42 w42Var = new w42();
                    w42Var.b = file3.getName();
                    w42Var.f = file3;
                    if (file3.isDirectory()) {
                        w42Var.a = R.drawable.files_folder;
                        w42Var.c = qf6.M0(2131750637, str);
                        v42Var = v42Var2;
                    } else {
                        this.c0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        w42Var.d = split.length > 1 ? split[split.length - 1] : "?";
                        v42Var = v42Var2;
                        w42Var.c = pl.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            w42Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(w42Var);
                }
                i++;
                v42Var2 = v42Var;
                str = null;
            }
            v42 v42Var3 = v42Var2;
            w42 w42Var2 = new w42();
            w42Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((u42) a10.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    w42Var2.c = qf6.M0(2131750637, null);
                } else {
                    w42Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                w42Var2.c = qf6.M0(2131750637, null);
            }
            w42Var2.a = R.drawable.files_folder;
            w42Var2.f = file2;
            arrayList3.add(0, w42Var2);
            if (this.d0 != null) {
                Collections.sort(v42Var3.e, new n42(this, (byte) 0));
            }
            n0();
            pl.y(r42Var);
            this.j0 = true;
            int topForScroll = getTopForScroll();
            v42Var3.f();
            this.Q.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            k0(e.getLocalizedMessage());
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0174, code lost:
    
        if (r4 == null) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0() {
        BufferedReader bufferedReader;
        x22 x22Var;
        int lastIndexOf;
        BufferedReader bufferedReader2 = null;
        this.d0 = null;
        this.c0 = false;
        this.M.e.clear();
        HashSet hashSet = new HashSet();
        if (Build.VERSION.SDK_INT >= 30) {
            Environment.isExternalStorageManager();
        }
        String path = Environment.getExternalStorageDirectory().getPath();
        String externalStorageState = Environment.getExternalStorageState();
        if (externalStorageState.equals("mounted") || externalStorageState.equals("mounted_ro")) {
            w42 w42Var = new w42();
            if (Environment.isExternalStorageRemovable()) {
                w42Var.b = qf6.M0(2131745552, null);
                w42Var.a = R.drawable.files_internal;
                w42Var.c = qf6.M0(2131750813, null);
            } else {
                w42Var.b = qf6.M0(2131748934, null);
                w42Var.a = R.drawable.files_storage;
                w42Var.c = qf6.M0(2131748936, null);
            }
            w42Var.f = Environment.getExternalStorageDirectory();
            this.M.e.add(w42Var);
            hashSet.add(path);
        }
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/mounts"));
        } catch (Exception e) {
            e = e;
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
            if (bufferedReader2 != null) {
            }
            throw th;
        }
        while (true) {
            try {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        if (readLine.contains("vfat") || readLine.contains("/mnt")) {
                            if (e21.a) {
                                ve4.b(readLine);
                            }
                            StringTokenizer stringTokenizer = new StringTokenizer(readLine, " ");
                            stringTokenizer.nextToken();
                            String nextToken = stringTokenizer.nextToken();
                            if (!hashSet.contains(nextToken) && readLine.contains("/dev/block/vold") && !readLine.contains("/mnt/secure") && !readLine.contains("/mnt/asec") && !readLine.contains("/mnt/obb") && !readLine.contains("/dev/mapper") && !readLine.contains("tmpfs")) {
                                if (!new File(nextToken).isDirectory() && (lastIndexOf = nextToken.lastIndexOf(47)) != -1) {
                                    String str = "/storage/" + nextToken.substring(lastIndexOf + 1);
                                    if (new File(str).isDirectory()) {
                                        nextToken = str;
                                    }
                                }
                                hashSet.add(nextToken);
                                try {
                                    w42 w42Var2 = new w42();
                                    if (nextToken.toLowerCase().contains("sd")) {
                                        w42Var2.b = qf6.M0(2131745552, null);
                                    } else {
                                        w42Var2.b = qf6.M0(2131750812, null);
                                    }
                                    w42Var2.c = qf6.M0(2131750813, null);
                                    w42Var2.a = R.drawable.files_internal;
                                    w42Var2.f = new File(nextToken);
                                    this.M.e.add(w42Var2);
                                } catch (Exception e2) {
                                    ve4.g(e2, true);
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    ve4.g(e, true);
                }
                try {
                    break;
                } catch (Exception e4) {
                    ve4.g(e4, true);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e5) {
                        ve4.g(e5, true);
                    }
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            File file = new File(a.b.getExternalFilesDir(null), "Telegram");
            if (file.exists()) {
                w42 w42Var3 = new w42();
                w42Var3.b = "Telegram";
                w42Var3.c = qf6.M0(2131754226, null);
                w42Var3.a = R.drawable.files_folder;
                w42Var3.f = file;
                this.M.e.add(w42Var3);
            }
        } catch (Exception e6) {
            ve4.g(e6, true);
        }
        if (!this.r0 && ((x22Var = this.d) == null || !x22Var.I0)) {
            w42 w42Var4 = new w42();
            w42Var4.b = qf6.M0(2131750437, null);
            w42Var4.c = qf6.M0(2131750430, null);
            w42Var4.a = R.drawable.files_gallery;
            w42Var4.f = null;
            this.M.e.add(w42Var4);
        }
        if (this.m0) {
            w42 w42Var5 = new w42();
            w42Var5.b = qf6.M0(2131753937, null);
            w42Var5.c = qf6.M0(2131748058, null);
            w42Var5.a = R.drawable.files_music;
            w42Var5.f = null;
            this.M.e.add(w42Var5);
        }
        if (!((ArrayList) this.M.h).isEmpty()) {
            this.c0 = true;
        }
        pl.y(this.K);
        this.j0 = true;
        this.M.f();
    }

    @Override // l22
    public int getButtonsHideOffset() {
        return pl.M(62.0f);
    }

    @Override // l22
    public int getCurrentItemTop() {
        r42 r42Var = this.K;
        if (r42Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = r42Var.getChildAt(0);
        wb9 wb9Var = (wb9) r42Var.H(childAt);
        int y = ((((int) childAt.getY()) - this.d.T.c) - pl.M(4.0f)) - pl.M(8.0f);
        if (y > 0 && wb9Var != null && wb9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || wb9Var == null || wb9Var.b() != 0) {
            y = i;
        }
        return pl.M(13.0f) + y;
    }

    @Override // l22
    public int getFirstOffset() {
        return pl.M(5.0f) + getListTopPadding();
    }

    @Override // l22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // l22
    public int getSelectedItemsCount() {
        return this.i0.size() + this.g0.size();
    }

    @Override // l22
    public ArrayList<wub> getThemeDescriptions() {
        ArrayList<wub> arrayList = new ArrayList<>();
        arrayList.add(new wub(this.R.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.j5));
        int i = wtb.A5;
        r42 r42Var = this.K;
        arrayList.add(new wub(r42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(r42Var, 32, new Class[]{fia.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.b7));
        arrayList.add(new wub(r42Var, 48, new Class[]{fia.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.a7));
        arrayList.add(new wub(r42Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.i6));
        arrayList.add(new wub(r42Var, 0, new Class[]{View.class}, wtb.j0, (Drawable[]) null, (vub) null, wtb.d7));
        arrayList.add(new wub(r42Var, 4, new Class[]{oka.class}, new String[]{"nameTextView"}, (Drawable[]) null, (vub) null, wtb.G6));
        arrayList.add(new wub(r42Var, 4, new Class[]{oka.class}, new String[]{"dateTextView"}, (Drawable[]) null, (vub) null, wtb.A6));
        arrayList.add(new wub(r42Var, TLObject.FLAG_13, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.i7));
        arrayList.add(new wub(r42Var, TLObject.FLAG_14, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.k7));
        arrayList.add(new wub(r42Var, 8, new Class[]{oka.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (vub) null, wtb.qj));
        arrayList.add(new wub(r42Var, 40, new Class[]{oka.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (vub) null, wtb.rj));
        arrayList.add(new wub(r42Var, 4, new Class[]{oka.class}, new String[]{"extTextView"}, (Drawable[]) null, (vub) null, wtb.sj));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h0(View view, Object obj) {
        boolean z;
        boolean z2 = obj instanceof w42;
        ArrayList arrayList = this.h0;
        x22 x22Var = this.d;
        HashMap hashMap = this.g0;
        HashMap hashMap2 = this.i0;
        boolean z3 = false;
        if (!z2) {
            if (obj instanceof u87) {
                u87 u87Var = (u87) obj;
                mj4 mj4Var = new mj4(u87Var.f1(), u87.B0(u87Var.k));
                if (hashMap2.containsKey(mj4Var)) {
                    hashMap2.remove(mj4Var);
                } else if (hashMap2.size() < 100) {
                    hashMap2.put(mj4Var, u87Var);
                    z3 = true;
                }
                z = z3;
                if (x22Var.I0) {
                }
            }
            return false;
        }
        w42 w42Var = (w42) obj;
        File file = w42Var.f;
        if (file != null && !file.isDirectory()) {
            String absolutePath = w42Var.f.getAbsolutePath();
            if (hashMap.containsKey(absolutePath)) {
                hashMap.remove(absolutePath);
                arrayList.remove(absolutePath);
                z = false;
            } else {
                if (!w42Var.f.canRead()) {
                    k0(qf6.M0(2131754706, null));
                    return false;
                }
                if (this.l0 && w42Var.e == null) {
                    k0(qf6.a0("PassportUploadNotImage", null, 2131747164, new Object[0]));
                    return false;
                }
                if ((w42Var.f.length() > 2097152000 && !ygc.h(ygc.t0).p()) || w42Var.f.length() > 4194304000L) {
                    k86 k86Var = new k86(6, ygc.t0, null, x22Var.b.getContext(), x22Var.k1);
                    k86Var.E2 = true;
                    k86Var.r1();
                    k86Var.show();
                    return false;
                }
                if (this.k0 >= 0) {
                    int size = hashMap.size();
                    int i = this.k0;
                    if (size >= i) {
                        k0(qf6.a0("PassportUploadMaxReached", null, 2131747165, qf6.G(i, "Files", new Object[0])));
                        return false;
                    }
                }
                if ((!this.r0 || d0(w42Var.f)) && w42Var.f.length() != 0) {
                    boolean z4 = x22Var.c2;
                    hashMap.put(absolutePath, w42Var);
                    arrayList.add(absolutePath);
                    z = true;
                }
            }
            this.j0 = false;
            if (x22Var.I0) {
                if (view instanceof oka) {
                    ((oka) view).b(z, true);
                }
                x22Var.m1(z ? 1 : 2);
                return true;
            }
            if ((!hashMap.isEmpty() || !hashMap2.isEmpty()) && this.f0 != null && !this.W) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = hashMap2.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((u87) hashMap2.get((mj4) it.next()));
                }
                this.f0.l(new ArrayList(arrayList), null, null, arrayList2, false, 0, 0L, false, 0L);
            }
            return true;
        }
        return false;
    }

    @Override // l22
    public final void i() {
        ira iraVar = this.R;
        if (iraVar != null) {
            try {
                if (iraVar.getSearchField() != null) {
                    iraVar.getSearchField().setCursorColor(wtb.v0(wtb.j5, this.c));
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        v42 v42Var = this.N;
        v42Var.f.clear();
        ArrayList arrayList = v42Var.f;
        v42 v42Var2 = this.M;
        arrayList.addAll(v42Var2.f);
        ArrayList arrayList2 = v42Var.e;
        arrayList2.clear();
        arrayList2.addAll(v42Var2.e);
        ArrayList arrayList3 = (ArrayList) v42Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) v42Var2.h);
        v42Var.f();
        r42 r42Var = this.L;
        r42Var.setVisibility(0);
        r42 r42Var2 = this.K;
        r42Var.setPadding(r42Var2.getPaddingLeft(), r42Var2.getPaddingTop(), r42Var2.getPaddingRight(), r42Var2.getPaddingBottom());
        z32 z32Var = this.Q;
        int K0 = z32Var.K0();
        if (K0 < 0 || (m = z32Var.m(K0)) == null) {
            return;
        }
        this.O.g1(K0, m.getTop() - r42Var.getPaddingTop());
    }

    @Override // l22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        r42 r42Var = this.L;
        int indexOfChild = indexOfChild(r42Var);
        r42 r42Var2 = this.K;
        if (indexOfChild < indexOfChild(r42Var2)) {
            arrayList.add(r42Var);
            arrayList.add(r42Var2);
        } else {
            arrayList.add(r42Var2);
            arrayList.add(r42Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(final int i) {
        r42 r42Var;
        final float M;
        ValueAnimator ofFloat;
        ValueAnimator valueAnimator = this.t0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.J = i;
        int i2 = 0;
        while (true) {
            int childCount = getChildCount();
            r42Var = this.K;
            if (i2 >= childCount) {
                i2 = 0;
                break;
            } else if (getChildAt(i2) == r42Var) {
                break;
            } else {
                i2++;
            }
        }
        r42 r42Var2 = this.L;
        if (i == 1) {
            M = pl.M(150.0f);
            r42Var2.setAlpha(1.0f);
            r42Var2.setScaleX(1.0f);
            r42Var2.setScaleY(1.0f);
            r42Var2.setTranslationX(0.0f);
            removeView(r42Var2);
            addView(r42Var2, i2);
            r42Var2.setVisibility(0);
            r42Var.setTranslationX(M);
            r42Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.t0 = ofFloat;
        } else {
            M = pl.M(150.0f);
            r42Var.setAlpha(0.0f);
            r42Var.setScaleX(0.95f);
            r42Var.setScaleY(0.95f);
            r42Var2.setScaleX(1.0f);
            r42Var2.setScaleY(1.0f);
            r42Var2.setTranslationX(0.0f);
            r42Var2.setAlpha(1.0f);
            removeView(r42Var2);
            addView(r42Var2, i2 + 1);
            r42Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.t0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o42
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                d52 d52Var = d52.this;
                r42 r42Var3 = d52Var.K;
                r42 r42Var4 = d52Var.L;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    r42Var3.setTranslationX(f);
                    r42Var3.setAlpha(1.0f - floatValue);
                    r42Var3.invalidate();
                    r42Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    r42Var4.setScaleX(f2);
                    r42Var4.setScaleY(f2);
                    return;
                }
                r42Var4.setTranslationX(f);
                r42Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                r42Var4.invalidate();
                r42Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                r42Var3.setScaleX(f3);
                r42Var3.setScaleY(f3);
                r42Var4.invalidate();
            }
        });
        this.t0.addListener(new a91((Object) this, (byte) 16));
        ValueAnimator valueAnimator2 = this.t0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.t0.setInterpolator(k63.f);
        this.t0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = qf6.M0(R.string.AppName, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = str;
        a10.u(null, 2131747545, alertDialog$Builder, null);
    }

    public final void l0() {
        sc9 adapter = this.K.getAdapter();
        boolean z = true;
        c52 c52Var = this.P;
        if (adapter != c52Var ? this.M.b() != 1 : !(c52Var.s.isEmpty() && c52Var.Q.isEmpty())) {
            z = false;
        }
        this.a0.setVisibility(z ? 0 : 8);
        m0();
    }

    public final void m0() {
        View childAt;
        q42 q42Var = this.a0;
        if (q42Var.getVisibility() != 0 || (childAt = this.K.getChildAt(0)) == null) {
            return;
        }
        float translationY = q42Var.getTranslationY();
        this.b0 = (childAt.getTop() + (q42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        q42Var.setTranslationY(translationY);
    }

    public final void n0() {
        ira iraVar = this.R;
        if (iraVar == null || iraVar.w()) {
            return;
        }
        iraVar.setVisibility((this.u0 && (this.c0 || this.M.f.isEmpty())) ? 0 : 8);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    @Override // l22
    public final int q() {
        return 1;
    }

    @Override // l22
    public final boolean r() {
        v42 v42Var = this.M;
        if (v42Var.f.size() <= 0) {
            return false;
        }
        i0();
        u42 u42Var = (u42) en4.l(1, v42Var.f);
        setHeaderTitle(u42Var.b);
        int topForScroll = getTopForScroll();
        File file = u42Var.a;
        if (file != null) {
            f0(file);
        } else {
            g0();
        }
        n0();
        this.Q.g1(0, topForScroll);
        j0(2);
        return true;
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.l0 = z;
    }

    public void setDelegate(t42 t42Var) {
        this.f0 = t42Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.k0 = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // l22
    public final void v() {
        try {
            if (this.e0) {
                a.b.unregisterReceiver(this.s0);
                this.e0 = false;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        this.d.h2.w(true);
        hra C = this.d.h2.C();
        C.removeView(this.S);
        C.removeView(this.R);
    }

    @Override // l22
    public final void z(boolean z) {
        this.u0 = z;
        this.S.setVisibility(z ? 0 : 8);
        if (z) {
            n0();
        } else {
            this.R.setVisibility(8);
        }
    }
}
