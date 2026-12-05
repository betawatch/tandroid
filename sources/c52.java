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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c52 extends k22 {
    public byte J;
    public final q42 K;
    public final q42 L;
    public final u42 M;
    public final u42 N;
    public final wg4 O;
    public final b52 P;
    public final y32 Q;
    public final usa R;
    public final usa S;
    public final xk4 T;
    public AnimatorSet U;
    public final vn4 V;
    public boolean W;
    public final p42 a0;
    public float b0;
    public boolean c0;
    public File d0;
    public boolean e0;
    public s42 f0;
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

    public c52(int i, w22 w22Var, hvb hvbVar, Context context) {
        super(w22Var, hvbVar, context);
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
        u42 u42Var = new u42(this, context);
        this.M = u42Var;
        final byte b3 = 1;
        this.m0 = i == 1;
        byte b4 = 2;
        boolean z = i == 2;
        this.r0 = z;
        this.q0 = tla.H0;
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
                            if (j <= kh7.s1(nic.t0).n4.d1.f() * 1000) {
                                try {
                                    if (j2 <= kh7.s1(nic.t0).n4.c1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        v42 v42Var = new v42();
                                        v42Var.b = file.getName();
                                        v42Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        v42Var.d = split.length > 1 ? split[split.length - 1] : "?";
                                        v42Var.c = pl.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            v42Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.M.h).add(v42Var);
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
                    ef4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) u42Var.h, new m42(this, (byte) 1));
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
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
        tsa D = this.d.h2.D();
        usa a = D.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new p20(this, b4);
        this.R = a;
        a.setSearchFieldHint(ag6.M0(2131745508, null));
        a.setContentDescription(ag6.M0(2131745508, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = lvb.j5;
        jwb.X(searchField, i2, hvbVar);
        jwb.v(searchField, i2, hvbVar);
        jwb.D(searchField, lvb.Me, hvbVar);
        usa a2 = D.a(6, this.q0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        this.S = a2;
        a2.setContentDescription(ag6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        vn4 vn4Var = new vn4(context, hvbVar);
        this.V = vn4Var;
        addView(vn4Var);
        p42 p42Var = new p42(this, context, vn4Var, hvbVar);
        this.a0 = p42Var;
        addView(p42Var, j0f.c(-1.0f, -1));
        p42Var.setVisibility(8);
        p42Var.setOnTouchListener(new d12((byte) 1));
        q42 q42Var = new q42(this, context, hvbVar, (byte) 0);
        this.L = q42Var;
        q42Var.setSectionsType(2);
        q42Var.setVerticalScrollBarEnabled(false);
        wg4 wg4Var = new wg4(pl.M(56.0f), 0, q42Var);
        this.O = wg4Var;
        q42Var.setLayoutManager(wg4Var);
        q42Var.setClipToPadding(false);
        u42 u42Var2 = new u42(this, context);
        this.N = u42Var2;
        q42Var.setAdapter(u42Var2);
        addView(q42Var, j0f.c(-1.0f, -1));
        q42Var.setVisibility(8);
        q42 q42Var2 = new q42(this, context, hvbVar, (byte) 1);
        this.K = q42Var2;
        q42Var2.x1();
        setBlur3Capture(q42Var2);
        this.r = true;
        this.n = true;
        q42Var2.setSectionsType(2);
        q42Var2.setVerticalScrollBarEnabled(false);
        y32 y32Var = new y32(this, pl.M(56.0f) + this.d.T.c, q42Var2, b3);
        this.Q = y32Var;
        q42Var2.setLayoutManager(y32Var);
        q42Var2.setClipToPadding(false);
        q42Var2.setAdapter(this.M);
        addView(q42Var2, j0f.c(-1.0f, -1));
        this.P = new b52(this, context);
        q42Var2.setOnScrollListener(new y(this, (byte) 20));
        q42Var2.setOnItemClickListener(new hd9(this) { // from class: l42
            public final /* synthetic */ c52 b;

            {
                this.b = this;
            }

            @Override // hd9
            public final void c(int i3, View view) {
                byte b5 = b;
                c52 c52Var = this.b;
                switch (b5) {
                    case 0:
                        c52Var.e0(i3, view);
                        break;
                    default:
                        xk4 xk4Var = c52Var.T;
                        xk4Var.M0(true);
                        b52 b52Var = c52Var.P;
                        ArrayList arrayList = xk4Var.f3;
                        vk4 vk4Var = arrayList.isEmpty() ? xk4.k3[i3] : (vk4) arrayList.get(i3);
                        w22 w22Var2 = b52Var.Y.d;
                        ArrayList arrayList2 = b52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (vk4Var.b((vk4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(vk4Var);
                        w22Var2.h2.setSearchFilter(vk4Var);
                        w22Var2.h2.setSearchFieldText("");
                        b52Var.a0(null, null, true);
                        break;
                }
            }
        });
        q42Var2.setOnItemLongClickListener(new se1((Object) this, (byte) 16));
        xk4 xk4Var = new xk4(context, hvbVar);
        this.T = xk4Var;
        xk4Var.setOnItemClickListener(new hd9(this) { // from class: l42
            public final /* synthetic */ c52 b;

            {
                this.b = this;
            }

            @Override // hd9
            public final void c(int i3, View view) {
                byte b5 = b3;
                c52 c52Var = this.b;
                switch (b5) {
                    case 0:
                        c52Var.e0(i3, view);
                        break;
                    default:
                        xk4 xk4Var2 = c52Var.T;
                        xk4Var2.M0(true);
                        b52 b52Var = c52Var.P;
                        ArrayList arrayList = xk4Var2.f3;
                        vk4 vk4Var = arrayList.isEmpty() ? xk4.k3[i3] : (vk4) arrayList.get(i3);
                        w22 w22Var2 = b52Var.Y.d;
                        ArrayList arrayList2 = b52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (vk4Var.b((vk4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(vk4Var);
                        w22Var2.h2.setSearchFilter(vk4Var);
                        w22Var2.h2.setSearchFieldText("");
                        b52Var.a0(null, null, true);
                        break;
                }
            }
        });
        jwb.h(lvb.h5, hvbVar, xk4Var);
        addView(xk4Var, j0f.e(-1, 44, 48));
        xk4Var.setTranslationY(-pl.M(44.0f));
        xk4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        q42 q42Var = this.K;
        View childAt = q42Var.getChildAt(0);
        ue9 H = q42Var.H(childAt);
        int i = -q42Var.getPaddingTop();
        return (H == null || H.b() != 0) ? i : childAt.getTop() + i;
    }

    @Override // k22
    public final void I(int i) {
        if (i == 6) {
            tla.H0 = !tla.H0;
            SharedPreferences.Editor edit = kh7.e1().edit();
            edit.putBoolean("sortFilesByName", tla.H0);
            edit.apply();
            this.q0 = tla.H0;
            u42 u42Var = this.M;
            Collections.sort((ArrayList) u42Var.h, new m42(this, (byte) 1));
            if (this.d0 != null) {
                Collections.sort(u42Var.e, new m42(this, (byte) 0));
            }
            u42Var.f();
            this.S.setIcon(this.q0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        }
    }

    @Override // k22
    public final void N(int i, int i2) {
        int M;
        w22 w22Var = this.d;
        nsa nsaVar = w22Var.h2;
        f22 f22Var = w22Var.y2;
        boolean z = nsaVar.N || f22Var.R() > pl.M(20.0f);
        w22Var.J = !z;
        if (z || f22Var.R() > pl.M(20.0f)) {
            M = pl.M(56.0f);
        } else {
            M = (w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pl.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        }
        this.K.w1(0, M + w22Var.T.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.T.getLayoutParams()).topMargin = w22Var.N0() + w22Var.T.c;
    }

    @Override // k22
    public final void O() {
        u42 u42Var = this.M;
        if (u42Var != null) {
            u42Var.f();
        }
        b52 b52Var = this.P;
        if (b52Var != null) {
            b52Var.f();
        }
    }

    @Override // k22
    public final void T(k22 k22Var) {
        this.g0.clear();
        this.i0.clear();
        this.P.S.clear();
        this.h0.clear();
        this.M.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(ag6.M0(2131745329, null));
        this.Q.g1(0, 0);
    }

    @Override // k22
    public final void V() {
        this.K.C0(0);
    }

    @Override // k22
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.g0.size();
        HashMap hashMap = this.i0;
        if ((size == 0 && hashMap.size() == 0) || this.f0 == null || this.W) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((e97) hashMap.get((wj4) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList(this.h0);
        w22 w22Var = this.d;
        CharSequence[] charSequenceArr = {w22Var.j0().getText()};
        final ArrayList Y = sw6.d0(w22Var.N2).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return rj.Y(w22Var.N2, w22Var.k0(), w22Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new fkc() { // from class: k42
            @Override // fkc
            public final void a(Object obj) {
                c52 c52Var = c52.this;
                c52Var.W = true;
                c52Var.f0.l(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                c52Var.d.W(true);
            }
        }, 0L);
    }

    @Override // k22
    public final boolean Z() {
        return false;
    }

    public final void c0(File file) {
        File[] listFiles = file.listFiles();
        File k = ze4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    v42 v42Var = new v42();
                    v42Var.b = file2.getName();
                    v42Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    v42Var.d = split.length > 1 ? split[split.length - 1] : "?";
                    v42Var.c = pl.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        v42Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.M.h).add(v42Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ze4.E(file));
        if (file.length() == 0 || mimeTypeFromExtension == null || !nt9.i.contains(mimeTypeFromExtension)) {
            new c41(this.d.b, null).u(ag6.a0("InvalidFormatError", null, 2131748927, new Object[0]), ag6.M0(2131751060, null), null).j();
            return false;
        }
        if (file.length() > kh7.s1(nic.t0).n4.c1.f()) {
            new c41(this.d.b, null).u(ag6.a0("TooLargeError", null, 2131743637, new Object[0]), ag6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(kh7.s1(nic.t0).n4.c1.f() / 1024)), null).j();
            return false;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception unused) {
            i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i <= kh7.s1(nic.t0).n4.d1.f() * 1000) {
            return true;
        }
        new c41(this.d.b, null).u(ag6.a0("TooLongError", null, 2131743636, new Object[0]), ag6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(kh7.s1(nic.t0).n4.d1.f())), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        int i2;
        yd9 adapter = this.K.getAdapter();
        u42 u42Var = this.M;
        if (adapter == u42Var) {
            O = u42Var.E(i);
        } else {
            b52 b52Var = this.P;
            O = b52Var.O(b52Var.S(i), b52Var.Q(i));
        }
        if (!(O instanceof v42)) {
            h0(view, O);
            return;
        }
        v42 v42Var = (v42) O;
        File file = v42Var.f;
        boolean isExternalStorageManager = Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : false;
        if (!e21.b && (((i2 = v42Var.a) == R.drawable.files_storage || i2 == R.drawable.files_internal) && !isExternalStorageManager)) {
            w22 w22Var = this.d;
            f22 f22Var = w22Var.y2;
            hvb hvbVar = w22Var.a;
            int i3 = w22Var.N2;
            if (w22Var.L2 == null || w22Var.L0 - w22Var.M0 >= 0) {
                this.f0.z();
                return;
            } else if (kh7.s1(i3).N3() || kh7.s1(i3).n4.s1.f() <= w22Var.M0) {
                wub.y(null, 2131743636, new c41(f22Var, hvbVar), hvbVar);
                return;
            } else {
                new c41(f22Var, hvbVar).f(kh7.s1(i3).n4.s1.f(), new tr0(w22Var, (byte) 8)).j();
                return;
            }
        }
        if (file != null) {
            if (!file.isDirectory()) {
                h0(view, v42Var);
                return;
            }
            t42 t42Var = new t42();
            View childAt = this.K.getChildAt(0);
            ue9 H = this.K.H(childAt);
            if (H != null) {
                H.b();
                childAt.getTop();
                t42Var.a = this.d0;
                t42Var.b = getHeaderTitle() != null ? getHeaderTitle().toString() : null;
                i0();
                this.M.f.add(t42Var);
                if (!f0(file)) {
                    this.M.f.remove(t42Var);
                    return;
                } else {
                    j0(1);
                    setHeaderTitle(v42Var.b);
                    return;
                }
            }
            return;
        }
        int i4 = v42Var.a;
        if (i4 == R.drawable.files_gallery) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            e eVar = this.d.k1;
            bw1 bw1Var = eVar instanceof bw1 ? (bw1) eVar : null;
            rp rpVar = new rp((byte) 4);
            rpVar.q(rx4.n != null ? rx4.n.d : null, new k32((byte) 5));
            sf8 sf8Var = new sf8(0, (ms6) rpVar.f, hashMap, arrayList, 0, bw1Var != null, bw1Var, false);
            sf8Var.m0 = true;
            sf8Var.t0 = new z17(this, hashMap, arrayList);
            sf8Var.k0(this.k0, false);
            e eVar2 = this.d.k1;
            if (eVar2 != null) {
                eVar2.presentFragment(sf8Var);
            } else {
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(sf8Var);
                }
            }
            this.d.W(true);
            return;
        }
        if (i4 == R.drawable.files_music) {
            s42 s42Var = this.f0;
            if (s42Var != null) {
                s42Var.T();
                return;
            }
            return;
        }
        int topForScroll = getTopForScroll();
        i0();
        t42 t42Var2 = (t42) tg4.m(1, this.M.f);
        setHeaderTitle(t42Var2.b);
        File file2 = t42Var2.a;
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
        u42 u42Var;
        this.c0 = false;
        boolean canRead = file.canRead();
        q42 q42Var = this.K;
        String str = null;
        u42 u42Var2 = this.M;
        if (!canRead) {
            if ((!file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) && !file.getAbsolutePath().startsWith("/sdcard") && !file.getAbsolutePath().startsWith("/mnt/sdcard")) || Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro")) {
                k0(ag6.M0(2131754706, null));
                return false;
            }
            this.d0 = file;
            u42Var2.e.clear();
            Environment.getExternalStorageState();
            pl.y(q42Var);
            this.j0 = true;
            u42Var2.f();
            return true;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(ag6.M0(2131743475, null));
                return false;
            }
            this.d0 = file;
            ArrayList arrayList = u42Var2.e;
            ArrayList arrayList2 = u42Var2.f;
            ArrayList arrayList3 = u42Var2.e;
            arrayList.clear();
            File k = ze4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    u42Var = u42Var2;
                } else {
                    v42 v42Var = new v42();
                    v42Var.b = file3.getName();
                    v42Var.f = file3;
                    if (file3.isDirectory()) {
                        v42Var.a = R.drawable.files_folder;
                        v42Var.c = ag6.M0(2131750637, str);
                        u42Var = u42Var2;
                    } else {
                        this.c0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        v42Var.d = split.length > 1 ? split[split.length - 1] : "?";
                        u42Var = u42Var2;
                        v42Var.c = pl.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            v42Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(v42Var);
                }
                i++;
                u42Var2 = u42Var;
                str = null;
            }
            u42 u42Var3 = u42Var2;
            v42 v42Var2 = new v42();
            v42Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((t42) a10.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    v42Var2.c = ag6.M0(2131750637, null);
                } else {
                    v42Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                v42Var2.c = ag6.M0(2131750637, null);
            }
            v42Var2.a = R.drawable.files_folder;
            v42Var2.f = file2;
            arrayList3.add(0, v42Var2);
            if (this.d0 != null) {
                Collections.sort(u42Var3.e, new m42(this, (byte) 0));
            }
            n0();
            pl.y(q42Var);
            this.j0 = true;
            int topForScroll = getTopForScroll();
            u42Var3.f();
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
        w22 w22Var;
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
            v42 v42Var = new v42();
            if (Environment.isExternalStorageRemovable()) {
                v42Var.b = ag6.M0(2131745512, null);
                v42Var.a = R.drawable.files_internal;
                v42Var.c = ag6.M0(2131750813, null);
            } else {
                v42Var.b = ag6.M0(2131748934, null);
                v42Var.a = R.drawable.files_storage;
                v42Var.c = ag6.M0(2131748936, null);
            }
            v42Var.f = Environment.getExternalStorageDirectory();
            this.M.e.add(v42Var);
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
                                ef4.b(readLine);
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
                                    v42 v42Var2 = new v42();
                                    if (nextToken.toLowerCase().contains("sd")) {
                                        v42Var2.b = ag6.M0(2131745512, null);
                                    } else {
                                        v42Var2.b = ag6.M0(2131750812, null);
                                    }
                                    v42Var2.c = ag6.M0(2131750813, null);
                                    v42Var2.a = R.drawable.files_internal;
                                    v42Var2.f = new File(nextToken);
                                    this.M.e.add(v42Var2);
                                } catch (Exception e2) {
                                    ef4.g(e2, true);
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    ef4.g(e, true);
                }
                try {
                    break;
                } catch (Exception e4) {
                    ef4.g(e4, true);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e5) {
                        ef4.g(e5, true);
                    }
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            File file = new File(a.b.getExternalFilesDir(null), "Telegram");
            if (file.exists()) {
                v42 v42Var3 = new v42();
                v42Var3.b = "Telegram";
                v42Var3.c = ag6.M0(2131754226, null);
                v42Var3.a = R.drawable.files_folder;
                v42Var3.f = file;
                this.M.e.add(v42Var3);
            }
        } catch (Exception e6) {
            ef4.g(e6, true);
        }
        if (!this.r0 && ((w22Var = this.d) == null || !w22Var.I0)) {
            v42 v42Var4 = new v42();
            v42Var4.b = ag6.M0(2131750437, null);
            v42Var4.c = ag6.M0(2131750430, null);
            v42Var4.a = R.drawable.files_gallery;
            v42Var4.f = null;
            this.M.e.add(v42Var4);
        }
        if (this.m0) {
            v42 v42Var5 = new v42();
            v42Var5.b = ag6.M0(2131753937, null);
            v42Var5.c = ag6.M0(2131748058, null);
            v42Var5.a = R.drawable.files_music;
            v42Var5.f = null;
            this.M.e.add(v42Var5);
        }
        if (!((ArrayList) this.M.h).isEmpty()) {
            this.c0 = true;
        }
        pl.y(this.K);
        this.j0 = true;
        this.M.f();
    }

    @Override // k22
    public int getButtonsHideOffset() {
        return pl.M(62.0f);
    }

    @Override // k22
    public int getCurrentItemTop() {
        q42 q42Var = this.K;
        if (q42Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = q42Var.getChildAt(0);
        dd9 dd9Var = (dd9) q42Var.H(childAt);
        int y = ((((int) childAt.getY()) - this.d.T.c) - pl.M(4.0f)) - pl.M(8.0f);
        if (y > 0 && dd9Var != null && dd9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || dd9Var == null || dd9Var.b() != 0) {
            y = i;
        }
        return pl.M(13.0f) + y;
    }

    @Override // k22
    public int getFirstOffset() {
        return pl.M(5.0f) + getListTopPadding();
    }

    @Override // k22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // k22
    public int getSelectedItemsCount() {
        return this.i0.size() + this.g0.size();
    }

    @Override // k22
    public ArrayList<lwb> getThemeDescriptions() {
        ArrayList<lwb> arrayList = new ArrayList<>();
        arrayList.add(new lwb(this.R.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.j5));
        int i = lvb.A5;
        q42 q42Var = this.K;
        arrayList.add(new lwb(q42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(q42Var, 32, new Class[]{mja.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.b7));
        arrayList.add(new lwb(q42Var, 48, new Class[]{mja.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.a7));
        arrayList.add(new lwb(q42Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.i6));
        arrayList.add(new lwb(q42Var, 0, new Class[]{View.class}, lvb.j0, (Drawable[]) null, (kwb) null, lvb.d7));
        arrayList.add(new lwb(q42Var, 4, new Class[]{vla.class}, new String[]{"nameTextView"}, (Drawable[]) null, (kwb) null, lvb.G6));
        arrayList.add(new lwb(q42Var, 4, new Class[]{vla.class}, new String[]{"dateTextView"}, (Drawable[]) null, (kwb) null, lvb.A6));
        arrayList.add(new lwb(q42Var, TLObject.FLAG_13, new Class[]{vla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.i7));
        arrayList.add(new lwb(q42Var, TLObject.FLAG_14, new Class[]{vla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.k7));
        arrayList.add(new lwb(q42Var, 8, new Class[]{vla.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (kwb) null, lvb.qj));
        arrayList.add(new lwb(q42Var, 40, new Class[]{vla.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (kwb) null, lvb.rj));
        arrayList.add(new lwb(q42Var, 4, new Class[]{vla.class}, new String[]{"extTextView"}, (Drawable[]) null, (kwb) null, lvb.sj));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h0(View view, Object obj) {
        boolean z;
        boolean z2 = obj instanceof v42;
        ArrayList arrayList = this.h0;
        w22 w22Var = this.d;
        HashMap hashMap = this.g0;
        HashMap hashMap2 = this.i0;
        boolean z3 = false;
        if (!z2) {
            if (obj instanceof e97) {
                e97 e97Var = (e97) obj;
                wj4 wj4Var = new wj4(e97Var.f1(), e97.B0(e97Var.k));
                if (hashMap2.containsKey(wj4Var)) {
                    hashMap2.remove(wj4Var);
                } else if (hashMap2.size() < 100) {
                    hashMap2.put(wj4Var, e97Var);
                    z3 = true;
                }
                z = z3;
                if (w22Var.I0) {
                }
            }
            return false;
        }
        v42 v42Var = (v42) obj;
        File file = v42Var.f;
        if (file != null && !file.isDirectory()) {
            String absolutePath = v42Var.f.getAbsolutePath();
            if (hashMap.containsKey(absolutePath)) {
                hashMap.remove(absolutePath);
                arrayList.remove(absolutePath);
                z = false;
            } else {
                if (!v42Var.f.canRead()) {
                    k0(ag6.M0(2131754706, null));
                    return false;
                }
                if (this.l0 && v42Var.e == null) {
                    k0(ag6.a0("PassportUploadNotImage", null, 2131747124, new Object[0]));
                    return false;
                }
                if ((v42Var.f.length() > 2097152000 && !nic.h(nic.t0).p()) || v42Var.f.length() > 4194304000L) {
                    u86 u86Var = new u86(6, nic.t0, null, w22Var.b.getContext(), w22Var.k1);
                    u86Var.E2 = true;
                    u86Var.r1();
                    u86Var.show();
                    return false;
                }
                if (this.k0 >= 0) {
                    int size = hashMap.size();
                    int i = this.k0;
                    if (size >= i) {
                        k0(ag6.a0("PassportUploadMaxReached", null, 2131747125, ag6.G(i, "Files", new Object[0])));
                        return false;
                    }
                }
                if ((!this.r0 || d0(v42Var.f)) && v42Var.f.length() != 0) {
                    boolean z4 = w22Var.c2;
                    hashMap.put(absolutePath, v42Var);
                    arrayList.add(absolutePath);
                    z = true;
                }
            }
            this.j0 = false;
            if (w22Var.I0) {
                if (view instanceof vla) {
                    ((vla) view).b(z, true);
                }
                w22Var.m1(z ? 1 : 2);
                return true;
            }
            if ((!hashMap.isEmpty() || !hashMap2.isEmpty()) && this.f0 != null && !this.W) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = hashMap2.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((e97) hashMap2.get((wj4) it.next()));
                }
                this.f0.l(new ArrayList(arrayList), null, null, arrayList2, false, 0, 0L, false, 0L);
            }
            return true;
        }
        return false;
    }

    @Override // k22
    public final void i() {
        usa usaVar = this.R;
        if (usaVar != null) {
            try {
                if (usaVar.getSearchField() != null) {
                    usaVar.getSearchField().setCursorColor(lvb.v0(lvb.j5, this.c));
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        u42 u42Var = this.N;
        u42Var.f.clear();
        ArrayList arrayList = u42Var.f;
        u42 u42Var2 = this.M;
        arrayList.addAll(u42Var2.f);
        ArrayList arrayList2 = u42Var.e;
        arrayList2.clear();
        arrayList2.addAll(u42Var2.e);
        ArrayList arrayList3 = (ArrayList) u42Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) u42Var2.h);
        u42Var.f();
        q42 q42Var = this.L;
        q42Var.setVisibility(0);
        q42 q42Var2 = this.K;
        q42Var.setPadding(q42Var2.getPaddingLeft(), q42Var2.getPaddingTop(), q42Var2.getPaddingRight(), q42Var2.getPaddingBottom());
        y32 y32Var = this.Q;
        int K0 = y32Var.K0();
        if (K0 < 0 || (m = y32Var.m(K0)) == null) {
            return;
        }
        this.O.g1(K0, m.getTop() - q42Var.getPaddingTop());
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        q42 q42Var = this.L;
        int indexOfChild = indexOfChild(q42Var);
        q42 q42Var2 = this.K;
        if (indexOfChild < indexOfChild(q42Var2)) {
            arrayList.add(q42Var);
            arrayList.add(q42Var2);
        } else {
            arrayList.add(q42Var2);
            arrayList.add(q42Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(final int i) {
        q42 q42Var;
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
            q42Var = this.K;
            if (i2 >= childCount) {
                i2 = 0;
                break;
            } else if (getChildAt(i2) == q42Var) {
                break;
            } else {
                i2++;
            }
        }
        q42 q42Var2 = this.L;
        if (i == 1) {
            M = pl.M(150.0f);
            q42Var2.setAlpha(1.0f);
            q42Var2.setScaleX(1.0f);
            q42Var2.setScaleY(1.0f);
            q42Var2.setTranslationX(0.0f);
            removeView(q42Var2);
            addView(q42Var2, i2);
            q42Var2.setVisibility(0);
            q42Var.setTranslationX(M);
            q42Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.t0 = ofFloat;
        } else {
            M = pl.M(150.0f);
            q42Var.setAlpha(0.0f);
            q42Var.setScaleX(0.95f);
            q42Var.setScaleY(0.95f);
            q42Var2.setScaleX(1.0f);
            q42Var2.setScaleY(1.0f);
            q42Var2.setTranslationX(0.0f);
            q42Var2.setAlpha(1.0f);
            removeView(q42Var2);
            addView(q42Var2, i2 + 1);
            q42Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.t0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n42
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                c52 c52Var = c52.this;
                q42 q42Var3 = c52Var.K;
                q42 q42Var4 = c52Var.L;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    q42Var3.setTranslationX(f);
                    q42Var3.setAlpha(1.0f - floatValue);
                    q42Var3.invalidate();
                    q42Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    q42Var4.setScaleX(f2);
                    q42Var4.setScaleY(f2);
                    return;
                }
                q42Var4.setTranslationX(f);
                q42Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                q42Var4.invalidate();
                q42Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                q42Var3.setScaleX(f3);
                q42Var3.setScaleY(f3);
                q42Var4.invalidate();
            }
        });
        this.t0.addListener(new a91((Object) this, (byte) 16));
        ValueAnimator valueAnimator2 = this.t0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.t0.setInterpolator(j63.f);
        this.t0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = ag6.M0(R.string.AppName, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = str;
        a10.u(null, 2131747505, alertDialog$Builder, null);
    }

    public final void l0() {
        yd9 adapter = this.K.getAdapter();
        boolean z = true;
        b52 b52Var = this.P;
        if (adapter != b52Var ? this.M.b() != 1 : !(b52Var.s.isEmpty() && b52Var.Q.isEmpty())) {
            z = false;
        }
        this.a0.setVisibility(z ? 0 : 8);
        m0();
    }

    public final void m0() {
        View childAt;
        p42 p42Var = this.a0;
        if (p42Var.getVisibility() != 0 || (childAt = this.K.getChildAt(0)) == null) {
            return;
        }
        float translationY = p42Var.getTranslationY();
        this.b0 = (childAt.getTop() + (p42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        p42Var.setTranslationY(translationY);
    }

    public final void n0() {
        usa usaVar = this.R;
        if (usaVar == null || usaVar.w()) {
            return;
        }
        usaVar.setVisibility((this.u0 && (this.c0 || this.M.f.isEmpty())) ? 0 : 8);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    @Override // k22
    public final int q() {
        return 1;
    }

    @Override // k22
    public final boolean r() {
        u42 u42Var = this.M;
        if (u42Var.f.size() <= 0) {
            return false;
        }
        i0();
        t42 t42Var = (t42) tg4.m(1, u42Var.f);
        setHeaderTitle(t42Var.b);
        int topForScroll = getTopForScroll();
        File file = t42Var.a;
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

    public void setDelegate(s42 s42Var) {
        this.f0 = s42Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.k0 = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // k22
    public final void v() {
        try {
            if (this.e0) {
                a.b.unregisterReceiver(this.s0);
                this.e0 = false;
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        this.d.h2.w(true);
        tsa D = this.d.h2.D();
        D.removeView(this.S);
        D.removeView(this.R);
    }

    @Override // k22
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
