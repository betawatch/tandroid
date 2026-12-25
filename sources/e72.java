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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e72 extends m42 {
    public byte M;
    public final s62 N;
    public final s62 O;
    public final w62 P;
    public final w62 Q;
    public final km4 R;
    public final d72 S;
    public final a62 T;
    public final c4b U;
    public final c4b V;
    public final nq4 W;
    public AnimatorSet a0;
    public final nt4 b0;
    public boolean c0;
    public final r62 d0;
    public float e0;
    public boolean f0;
    public File g0;
    public boolean h0;
    public u62 i0;
    public final HashMap j0;
    public final ArrayList k0;
    public final HashMap l0;
    public boolean m0;
    public int n0;
    public boolean o0;
    public final boolean p0;
    public boolean q0;
    public int r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public final vl v0;
    public ValueAnimator w0;
    public boolean x0;

    public e72(int i, y42 y42Var, z6c z6cVar, Context context) {
        super(y42Var, z6cVar, context);
        Cursor cursor;
        final byte b = 0;
        this.h0 = false;
        this.j0 = new HashMap();
        this.k0 = new ArrayList();
        this.l0 = new HashMap();
        this.n0 = -1;
        this.r0 = -1;
        byte b2 = 3;
        this.v0 = new vl(this, b2);
        w62 w62Var = new w62(this, context);
        this.P = w62Var;
        final byte b3 = 1;
        this.p0 = i == 1;
        byte b4 = 2;
        boolean z = i == 2;
        this.u0 = z;
        this.t0 = xwa.I0;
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
                            if (j <= cq7.w1(yuc.w0).r4.h1.f() * 1000) {
                                try {
                                    if (j2 <= cq7.w1(yuc.w0).r4.g1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        x62 x62Var = new x62();
                                        x62Var.b = file.getName();
                                        x62Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        x62Var.d = split.length > 1 ? split[split.length - 1] : "?";
                                        x62Var.c = cn.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            x62Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.P.h).add(x62Var);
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
                    rk4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) w62Var.h, new o62(this, (byte) 1));
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
        this.q0 = false;
        if (!this.h0) {
            this.h0 = true;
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
                a.b.registerReceiver(this.v0, intentFilter, 4);
            } else {
                a.b.registerReceiver(this.v0, intentFilter);
            }
        }
        b4b F = this.d.k2.F();
        c4b a = F.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new j40(this, b4);
        this.U = a;
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        a.setContentDescription(uo6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = d7c.d5;
        f8c.X(searchField, i2, z6cVar);
        f8c.v(searchField, i2, z6cVar);
        f8c.D(searchField, d7c.Ge, z6cVar);
        c4b a2 = F.a(6, this.t0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        this.V = a2;
        a2.setContentDescription(uo6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        nt4 nt4Var = new nt4(context, z6cVar);
        this.b0 = nt4Var;
        addView(nt4Var);
        r62 r62Var = new r62(this, context, nt4Var, z6cVar);
        this.d0 = r62Var;
        addView(r62Var, eff.c(-1.0f, -1));
        r62Var.setVisibility(8);
        r62Var.setOnTouchListener(new atc((byte) 1));
        s62 s62Var = new s62(this, context, z6cVar, (byte) 0);
        this.O = s62Var;
        s62Var.setSectionsType(2);
        s62Var.setVerticalScrollBarEnabled(false);
        km4 km4Var = new km4(cn.M(56.0f), 0, s62Var);
        this.R = km4Var;
        s62Var.setLayoutManager(km4Var);
        s62Var.setClipToPadding(false);
        w62 w62Var2 = new w62(this, context);
        this.Q = w62Var2;
        s62Var.setAdapter(w62Var2);
        addView(s62Var, eff.c(-1.0f, -1));
        s62Var.setVisibility(8);
        s62 s62Var2 = new s62(this, context, z6cVar, (byte) 1);
        this.N = s62Var2;
        s62Var2.z1();
        setBlur3Capture(s62Var2);
        this.r = true;
        this.n = true;
        s62Var2.setSectionsType(2);
        s62Var2.setVerticalScrollBarEnabled(false);
        a62 a62Var = new a62(this, cn.M(56.0f) + this.d.W.c, s62Var2, b3);
        this.T = a62Var;
        s62Var2.setLayoutManager(a62Var);
        s62Var2.setClipToPadding(false);
        s62Var2.setAdapter(this.P);
        addView(s62Var2, eff.c(-1.0f, -1));
        this.S = new d72(this, context);
        s62Var2.setOnScrollListener(new x(this, (byte) 21));
        s62Var2.setOnItemClickListener(new in9(this) { // from class: n62
            public final /* synthetic */ e72 b;

            {
                this.b = this;
            }

            @Override // in9
            public final void d(int i3, View view) {
                byte b5 = b;
                e72 e72Var = this.b;
                switch (b5) {
                    case 0:
                        e72Var.e0(i3, view);
                        break;
                    default:
                        nq4 nq4Var = e72Var.W;
                        nq4Var.P0(true);
                        d72 d72Var = e72Var.S;
                        ArrayList arrayList = nq4Var.i3;
                        lq4 lq4Var = arrayList.isEmpty() ? nq4.n3[i3] : (lq4) arrayList.get(i3);
                        y42 y42Var2 = d72Var.b0.d;
                        ArrayList arrayList2 = d72Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (lq4Var.b((lq4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(lq4Var);
                        y42Var2.k2.setSearchFilter(lq4Var);
                        y42Var2.k2.setSearchFieldText("");
                        d72Var.a0(null, null, true);
                        break;
                }
            }
        });
        s62Var2.setOnItemLongClickListener(new ye1((Object) this, (byte) 17));
        nq4 nq4Var = new nq4(context, z6cVar);
        this.W = nq4Var;
        nq4Var.setOnItemClickListener(new in9(this) { // from class: n62
            public final /* synthetic */ e72 b;

            {
                this.b = this;
            }

            @Override // in9
            public final void d(int i3, View view) {
                byte b5 = b3;
                e72 e72Var = this.b;
                switch (b5) {
                    case 0:
                        e72Var.e0(i3, view);
                        break;
                    default:
                        nq4 nq4Var2 = e72Var.W;
                        nq4Var2.P0(true);
                        d72 d72Var = e72Var.S;
                        ArrayList arrayList = nq4Var2.i3;
                        lq4 lq4Var = arrayList.isEmpty() ? nq4.n3[i3] : (lq4) arrayList.get(i3);
                        y42 y42Var2 = d72Var.b0.d;
                        ArrayList arrayList2 = d72Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (lq4Var.b((lq4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(lq4Var);
                        y42Var2.k2.setSearchFilter(lq4Var);
                        y42Var2.k2.setSearchFieldText("");
                        d72Var.a0(null, null, true);
                        break;
                }
            }
        });
        f8c.h(d7c.b5, z6cVar, nq4Var);
        addView(nq4Var, eff.e(-1, 44, 48));
        nq4Var.setTranslationY(-cn.M(44.0f));
        nq4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        s62 s62Var = this.N;
        View childAt = s62Var.getChildAt(0);
        vo9 J = s62Var.J(childAt);
        int i = -s62Var.getPaddingTop();
        return (J == null || J.b() != 0) ? i : childAt.getTop() + i;
    }

    @Override // m42
    public final void B(boolean z) {
        this.x0 = z;
        this.V.setVisibility(z ? 0 : 8);
        if (z) {
            n0();
        } else {
            this.U.setVisibility(8);
        }
    }

    @Override // m42
    public final void J(int i) {
        if (i == 6) {
            xwa.I0 = !xwa.I0;
            SharedPreferences.Editor edit = cq7.g1().edit();
            edit.putBoolean("sortFilesByName", xwa.I0);
            edit.apply();
            this.t0 = xwa.I0;
            w62 w62Var = this.P;
            Collections.sort((ArrayList) w62Var.h, new o62(this, (byte) 1));
            if (this.g0 != null) {
                Collections.sort(w62Var.e, new o62(this, (byte) 0));
            }
            w62Var.f();
            this.V.setIcon(this.t0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        }
    }

    @Override // m42
    public final void M(int i, int i2) {
        int M;
        y42 y42Var = this.d;
        v3b v3bVar = y42Var.k2;
        h42 h42Var = y42Var.B2;
        boolean z = v3bVar.Q || h42Var.J() > cn.M(20.0f);
        y42Var.M = !z;
        if (z || h42Var.J() > cn.M(20.0f)) {
            M = cn.M(56.0f);
        } else {
            M = (y42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - cn.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        }
        this.N.y1(0, M + y42Var.W.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.W.getLayoutParams()).topMargin = y42Var.N0() + y42Var.W.c;
    }

    @Override // m42
    public final void N() {
        w62 w62Var = this.P;
        if (w62Var != null) {
            w62Var.f();
        }
        d72 d72Var = this.S;
        if (d72Var != null) {
            d72Var.f();
        }
    }

    @Override // m42
    public final void T(m42 m42Var) {
        this.j0.clear();
        this.l0.clear();
        this.S.V.clear();
        this.k0.clear();
        this.P.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(uo6.M0(2131745213, null));
        this.T.g1(0, 0);
    }

    @Override // m42
    public final void V() {
        this.N.E0(0);
    }

    @Override // m42
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.j0.size();
        HashMap hashMap = this.l0;
        if ((size == 0 && hashMap.size() == 0) || this.i0 == null || this.c0) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((qh7) hashMap.get((mp4) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList(this.k0);
        y42 y42Var = this.d;
        CharSequence[] charSequenceArr = {y42Var.i0().getText()};
        final ArrayList Z = i57.e0(y42Var.Q2).Z(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return el.Y(y42Var.Q2, y42Var.j0(), y42Var.e0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new cxc() { // from class: m62
            @Override // cxc
            public final void a(Object obj) {
                e72 e72Var = e72.this;
                e72Var.c0 = true;
                e72Var.i0.m(arrayList2, charSequence, Z, arrayList, z, i, j, z2, ((Long) obj).longValue());
                e72Var.d.V(true);
            }
        }, 0L);
    }

    @Override // m42
    public final boolean Z() {
        return false;
    }

    public final void c0(File file) {
        File[] listFiles = file.listFiles();
        File k = mk4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    x62 x62Var = new x62();
                    x62Var.b = file2.getName();
                    x62Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    x62Var.d = split.length > 1 ? split[split.length - 1] : "?";
                    x62Var.c = cn.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        x62Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.P.h).add(x62Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(mk4.F(file));
        if (file.length() == 0 || mimeTypeFromExtension == null || !i3a.i.contains(mimeTypeFromExtension)) {
            new b61(this.d.b, null).u(uo6.a0("InvalidFormatError", null, 2131748823, new Object[0]), uo6.M0(2131751026, null), null).j();
            return false;
        }
        if (file.length() > cq7.w1(yuc.w0).r4.g1.f()) {
            new b61(this.d.b, null).u(uo6.a0("TooLargeError", null, 2131743490, new Object[0]), uo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(cq7.w1(yuc.w0).r4.g1.f() / 1024)), null).j();
            return false;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception unused) {
            i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i <= cq7.w1(yuc.w0).r4.h1.f() * 1000) {
            return true;
        }
        new b61(this.d.b, null).u(uo6.a0("TooLongError", null, 2131743489, new Object[0]), uo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(cq7.w1(yuc.w0).r4.h1.f())), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        int i2;
        zn9 adapter = this.N.getAdapter();
        w62 w62Var = this.P;
        if (adapter == w62Var) {
            O = w62Var.E(i);
        } else {
            d72 d72Var = this.S;
            O = d72Var.O(d72Var.S(i), d72Var.Q(i));
        }
        if (!(O instanceof x62)) {
            h0(view, O);
            return;
        }
        x62 x62Var = (x62) O;
        File file = x62Var.f;
        boolean isExternalStorageManager = Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : false;
        byte b = 8;
        if (!e41.b && (((i2 = x62Var.a) == R.drawable.files_storage || i2 == R.drawable.files_internal) && !isExternalStorageManager)) {
            y42 y42Var = this.d;
            h42 h42Var = y42Var.B2;
            z6c z6cVar = y42Var.a;
            int i3 = y42Var.Q2;
            if (y42Var.O2 == null || y42Var.O0 - y42Var.P0 >= 0) {
                this.i0.E();
                return;
            } else if (cq7.w1(i3).S3() || cq7.w1(i3).r4.w1.f() <= y42Var.P0) {
                bxb.v(null, 2131743489, new b61(h42Var, z6cVar), z6cVar);
                return;
            } else {
                new b61(h42Var, z6cVar).f(cq7.w1(i3).r4.w1.f(), new tt0(y42Var, b)).j();
                return;
            }
        }
        if (file != null) {
            if (!file.isDirectory()) {
                h0(view, x62Var);
                return;
            }
            v62 v62Var = new v62();
            View childAt = this.N.getChildAt(0);
            vo9 J = this.N.J(childAt);
            if (J != null) {
                J.b();
                childAt.getTop();
                v62Var.a = this.g0;
                v62Var.b = getHeaderTitle() != null ? getHeaderTitle().toString() : null;
                i0();
                this.P.f.add(v62Var);
                if (!f0(file)) {
                    this.P.f.remove(v62Var);
                    return;
                } else {
                    j0(1);
                    setHeaderTitle(x62Var.b);
                    return;
                }
            }
            return;
        }
        int i4 = x62Var.a;
        if (i4 == R.drawable.files_gallery) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            e eVar = this.d.n1;
            wx1 wx1Var = eVar instanceof wx1 ? (wx1) eVar : null;
            fr frVar = new fr((byte) 5);
            frVar.q(v35.n != null ? v35.n.d : null, new zz1(b));
            gp8 gp8Var = new gp8(0, (b17) frVar.f, hashMap, arrayList, 0, wx1Var != null, wx1Var, false);
            gp8Var.p0 = true;
            gp8Var.w0 = new ma7(this, hashMap, arrayList);
            gp8Var.r0(this.n0, false);
            e eVar2 = this.d.n1;
            if (eVar2 != null) {
                eVar2.presentFragment(gp8Var);
            } else {
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(gp8Var);
                }
            }
            this.d.V(true);
            return;
        }
        if (i4 == R.drawable.files_music) {
            u62 u62Var = this.i0;
            if (u62Var != null) {
                u62Var.Y();
                return;
            }
            return;
        }
        int topForScroll = getTopForScroll();
        i0();
        v62 v62Var2 = (v62) pl4.n(1, this.P.f);
        setHeaderTitle(v62Var2.b);
        File file2 = v62Var2.a;
        if (file2 != null) {
            f0(file2);
        } else {
            g0();
        }
        n0();
        this.T.g1(0, topForScroll);
        j0(2);
    }

    public final boolean f0(File file) {
        File file2;
        w62 w62Var;
        this.f0 = false;
        boolean canRead = file.canRead();
        s62 s62Var = this.N;
        String str = null;
        w62 w62Var2 = this.P;
        if (!canRead) {
            if ((!file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) && !file.getAbsolutePath().startsWith("/sdcard") && !file.getAbsolutePath().startsWith("/mnt/sdcard")) || Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro")) {
                k0(uo6.M0(2131754706, null));
                return false;
            }
            this.g0 = file;
            w62Var2.e.clear();
            Environment.getExternalStorageState();
            cn.y(s62Var);
            this.m0 = true;
            w62Var2.f();
            return true;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(uo6.M0(2131743328, null));
                return false;
            }
            this.g0 = file;
            ArrayList arrayList = w62Var2.e;
            ArrayList arrayList2 = w62Var2.f;
            ArrayList arrayList3 = w62Var2.e;
            arrayList.clear();
            File k = mk4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    w62Var = w62Var2;
                } else {
                    x62 x62Var = new x62();
                    x62Var.b = file3.getName();
                    x62Var.f = file3;
                    if (file3.isDirectory()) {
                        x62Var.a = R.drawable.files_folder;
                        x62Var.c = uo6.M0(2131750603, str);
                        w62Var = w62Var2;
                    } else {
                        this.f0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        x62Var.d = split.length > 1 ? split[split.length - 1] : "?";
                        w62Var = w62Var2;
                        x62Var.c = cn.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            x62Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(x62Var);
                }
                i++;
                w62Var2 = w62Var;
                str = null;
            }
            w62 w62Var3 = w62Var2;
            x62 x62Var2 = new x62();
            x62Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((v62) y50.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    x62Var2.c = uo6.M0(2131750603, null);
                } else {
                    x62Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                x62Var2.c = uo6.M0(2131750603, null);
            }
            x62Var2.a = R.drawable.files_folder;
            x62Var2.f = file2;
            arrayList3.add(0, x62Var2);
            if (this.g0 != null) {
                Collections.sort(w62Var3.e, new o62(this, (byte) 0));
            }
            n0();
            cn.y(s62Var);
            this.m0 = true;
            int topForScroll = getTopForScroll();
            w62Var3.f();
            this.T.g1(0, topForScroll);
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
        y42 y42Var;
        int lastIndexOf;
        BufferedReader bufferedReader2 = null;
        this.g0 = null;
        this.f0 = false;
        this.P.e.clear();
        HashSet hashSet = new HashSet();
        if (Build.VERSION.SDK_INT >= 30) {
            Environment.isExternalStorageManager();
        }
        String path = Environment.getExternalStorageDirectory().getPath();
        String externalStorageState = Environment.getExternalStorageState();
        if (externalStorageState.equals("mounted") || externalStorageState.equals("mounted_ro")) {
            x62 x62Var = new x62();
            if (Environment.isExternalStorageRemovable()) {
                x62Var.b = uo6.M0(2131745402, null);
                x62Var.a = R.drawable.files_internal;
                x62Var.c = uo6.M0(2131750779, null);
            } else {
                x62Var.b = uo6.M0(2131748830, null);
                x62Var.a = R.drawable.files_storage;
                x62Var.c = uo6.M0(2131748832, null);
            }
            x62Var.f = Environment.getExternalStorageDirectory();
            this.P.e.add(x62Var);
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
                            if (e41.a) {
                                rk4.b(readLine);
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
                                    x62 x62Var2 = new x62();
                                    if (nextToken.toLowerCase().contains("sd")) {
                                        x62Var2.b = uo6.M0(2131745402, null);
                                    } else {
                                        x62Var2.b = uo6.M0(2131750778, null);
                                    }
                                    x62Var2.c = uo6.M0(2131750779, null);
                                    x62Var2.a = R.drawable.files_internal;
                                    x62Var2.f = new File(nextToken);
                                    this.P.e.add(x62Var2);
                                } catch (Exception e2) {
                                    rk4.g(e2, true);
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    rk4.g(e, true);
                }
                try {
                    break;
                } catch (Exception e4) {
                    rk4.g(e4, true);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e5) {
                        rk4.g(e5, true);
                    }
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            File file = new File(a.b.getExternalFilesDir(null), "Telegram");
            if (file.exists()) {
                x62 x62Var3 = new x62();
                x62Var3.b = "Telegram";
                x62Var3.c = uo6.M0(2131754194, null);
                x62Var3.a = R.drawable.files_folder;
                x62Var3.f = file;
                this.P.e.add(x62Var3);
            }
        } catch (Exception e6) {
            rk4.g(e6, true);
        }
        if (!this.u0 && ((y42Var = this.d) == null || !y42Var.L0)) {
            x62 x62Var4 = new x62();
            x62Var4.b = uo6.M0(2131750364, null);
            x62Var4.c = uo6.M0(2131750357, null);
            x62Var4.a = R.drawable.files_gallery;
            x62Var4.f = null;
            this.P.e.add(x62Var4);
        }
        if (this.p0) {
            x62 x62Var5 = new x62();
            x62Var5.b = uo6.M0(2131753905, null);
            x62Var5.c = uo6.M0(2131747949, null);
            x62Var5.a = R.drawable.files_music;
            x62Var5.f = null;
            this.P.e.add(x62Var5);
        }
        if (!((ArrayList) this.P.h).isEmpty()) {
            this.f0 = true;
        }
        cn.y(this.N);
        this.m0 = true;
        this.P.f();
    }

    @Override // m42
    public int getButtonsHideOffset() {
        return cn.M(62.0f);
    }

    @Override // m42
    public int getCurrentItemTop() {
        s62 s62Var = this.N;
        if (s62Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = s62Var.getChildAt(0);
        en9 en9Var = (en9) s62Var.J(childAt);
        int y = ((((int) childAt.getY()) - this.d.W.c) - cn.M(4.0f)) - cn.M(8.0f);
        if (y > 0 && en9Var != null && en9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || en9Var == null || en9Var.b() != 0) {
            y = i;
        }
        return cn.M(13.0f) + y;
    }

    @Override // m42
    public int getFirstOffset() {
        return cn.M(5.0f) + getListTopPadding();
    }

    @Override // m42
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // m42
    public int getSelectedItemsCount() {
        return this.l0.size() + this.j0.size();
    }

    @Override // m42
    public ArrayList<h8c> getThemeDescriptions() {
        ArrayList<h8c> arrayList = new ArrayList<>();
        arrayList.add(new h8c(this.U.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.d5));
        int i = d7c.u5;
        s62 s62Var = this.N;
        arrayList.add(new h8c(s62Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(s62Var, 32, new Class[]{qua.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.V6));
        arrayList.add(new h8c(s62Var, 48, new Class[]{qua.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.U6));
        arrayList.add(new h8c(s62Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.c6));
        arrayList.add(new h8c(s62Var, 0, new Class[]{View.class}, d7c.h0, (Drawable[]) null, (g8c) null, d7c.X6));
        arrayList.add(new h8c(s62Var, 4, new Class[]{zwa.class}, new String[]{"nameTextView"}, (Drawable[]) null, (g8c) null, d7c.A6));
        arrayList.add(new h8c(s62Var, 4, new Class[]{zwa.class}, new String[]{"dateTextView"}, (Drawable[]) null, (g8c) null, d7c.u6));
        arrayList.add(new h8c(s62Var, TLObject.FLAG_13, new Class[]{zwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.c7));
        arrayList.add(new h8c(s62Var, TLObject.FLAG_14, new Class[]{zwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.e7));
        arrayList.add(new h8c(s62Var, 8, new Class[]{zwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (g8c) null, d7c.ij));
        arrayList.add(new h8c(s62Var, 40, new Class[]{zwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (g8c) null, d7c.jj));
        arrayList.add(new h8c(s62Var, 4, new Class[]{zwa.class}, new String[]{"extTextView"}, (Drawable[]) null, (g8c) null, d7c.kj));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h0(View view, Object obj) {
        boolean z;
        boolean z2 = obj instanceof x62;
        ArrayList arrayList = this.k0;
        y42 y42Var = this.d;
        HashMap hashMap = this.j0;
        HashMap hashMap2 = this.l0;
        boolean z3 = false;
        if (!z2) {
            if (obj instanceof qh7) {
                qh7 qh7Var = (qh7) obj;
                mp4 mp4Var = new mp4(qh7Var.i1(), qh7.E0(qh7Var.k));
                if (hashMap2.containsKey(mp4Var)) {
                    hashMap2.remove(mp4Var);
                } else if (hashMap2.size() < 100) {
                    hashMap2.put(mp4Var, qh7Var);
                    z3 = true;
                }
                z = z3;
                if (y42Var.L0) {
                }
            }
            return false;
        }
        x62 x62Var = (x62) obj;
        File file = x62Var.f;
        if (file != null && !file.isDirectory()) {
            String absolutePath = x62Var.f.getAbsolutePath();
            if (hashMap.containsKey(absolutePath)) {
                hashMap.remove(absolutePath);
                arrayList.remove(absolutePath);
                z = false;
            } else {
                if (!x62Var.f.canRead()) {
                    k0(uo6.M0(2131754706, null));
                    return false;
                }
                if (this.o0 && x62Var.e == null) {
                    k0(uo6.a0("PassportUploadNotImage", null, 2131747015, new Object[0]));
                    return false;
                }
                if ((x62Var.f.length() > 2097152000 && !yuc.h(yuc.w0).p()) || x62Var.f.length() > 4194304000L) {
                    ph6 ph6Var = new ph6(6, yuc.w0, null, y42Var.b.getContext(), y42Var.n1);
                    ph6Var.H2 = true;
                    ph6Var.s1();
                    ph6Var.show();
                    return false;
                }
                if (this.n0 >= 0) {
                    int size = hashMap.size();
                    int i = this.n0;
                    if (size >= i) {
                        k0(uo6.a0("PassportUploadMaxReached", null, 2131747016, uo6.G(i, "Files", new Object[0])));
                        return false;
                    }
                }
                if ((!this.u0 || d0(x62Var.f)) && x62Var.f.length() != 0) {
                    boolean z4 = y42Var.f2;
                    hashMap.put(absolutePath, x62Var);
                    arrayList.add(absolutePath);
                    z = true;
                }
            }
            this.m0 = false;
            if (y42Var.L0) {
                if (view instanceof zwa) {
                    ((zwa) view).b(z, true);
                }
                y42Var.m1(z ? 1 : 2);
                return true;
            }
            if ((!hashMap.isEmpty() || !hashMap2.isEmpty()) && this.i0 != null && !this.c0) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = hashMap2.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((qh7) hashMap2.get((mp4) it.next()));
                }
                this.i0.m(new ArrayList(arrayList), null, null, arrayList2, false, 0, 0L, false, 0L);
            }
            return true;
        }
        return false;
    }

    @Override // m42
    public final void i() {
        c4b c4bVar = this.U;
        if (c4bVar != null) {
            try {
                if (c4bVar.getSearchField() != null) {
                    c4bVar.getSearchField().setCursorColor(d7c.u0(d7c.d5, this.c));
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        w62 w62Var = this.Q;
        w62Var.f.clear();
        ArrayList arrayList = w62Var.f;
        w62 w62Var2 = this.P;
        arrayList.addAll(w62Var2.f);
        ArrayList arrayList2 = w62Var.e;
        arrayList2.clear();
        arrayList2.addAll(w62Var2.e);
        ArrayList arrayList3 = (ArrayList) w62Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) w62Var2.h);
        w62Var.f();
        s62 s62Var = this.O;
        s62Var.setVisibility(0);
        s62 s62Var2 = this.N;
        s62Var.setPadding(s62Var2.getPaddingLeft(), s62Var2.getPaddingTop(), s62Var2.getPaddingRight(), s62Var2.getPaddingBottom());
        a62 a62Var = this.T;
        int K0 = a62Var.K0();
        if (K0 < 0 || (m = a62Var.m(K0)) == null) {
            return;
        }
        this.R.g1(K0, m.getTop() - s62Var.getPaddingTop());
    }

    @Override // m42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.d0);
        s62 s62Var = this.O;
        int indexOfChild = indexOfChild(s62Var);
        s62 s62Var2 = this.N;
        if (indexOfChild < indexOfChild(s62Var2)) {
            arrayList.add(s62Var);
            arrayList.add(s62Var2);
        } else {
            arrayList.add(s62Var2);
            arrayList.add(s62Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(final int i) {
        s62 s62Var;
        final float M;
        ValueAnimator ofFloat;
        ValueAnimator valueAnimator = this.w0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M = i;
        int i2 = 0;
        while (true) {
            int childCount = getChildCount();
            s62Var = this.N;
            if (i2 >= childCount) {
                i2 = 0;
                break;
            } else if (getChildAt(i2) == s62Var) {
                break;
            } else {
                i2++;
            }
        }
        s62 s62Var2 = this.O;
        if (i == 1) {
            M = cn.M(150.0f);
            s62Var2.setAlpha(1.0f);
            s62Var2.setScaleX(1.0f);
            s62Var2.setScaleY(1.0f);
            s62Var2.setTranslationX(0.0f);
            removeView(s62Var2);
            addView(s62Var2, i2);
            s62Var2.setVisibility(0);
            s62Var.setTranslationX(M);
            s62Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.w0 = ofFloat;
        } else {
            M = cn.M(150.0f);
            s62Var.setAlpha(0.0f);
            s62Var.setScaleX(0.95f);
            s62Var.setScaleY(0.95f);
            s62Var2.setScaleX(1.0f);
            s62Var2.setScaleY(1.0f);
            s62Var2.setTranslationX(0.0f);
            s62Var2.setAlpha(1.0f);
            removeView(s62Var2);
            addView(s62Var2, i2 + 1);
            s62Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p62
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                e72 e72Var = e72.this;
                s62 s62Var3 = e72Var.N;
                s62 s62Var4 = e72Var.O;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    s62Var3.setTranslationX(f);
                    s62Var3.setAlpha(1.0f - floatValue);
                    s62Var3.invalidate();
                    s62Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    s62Var4.setScaleX(f2);
                    s62Var4.setScaleY(f2);
                    return;
                }
                s62Var4.setTranslationX(f);
                s62Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                s62Var4.invalidate();
                s62Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                s62Var3.setScaleX(f3);
                s62Var3.setScaleY(f3);
                s62Var4.invalidate();
            }
        });
        this.w0.addListener(new p01(this, (byte) 19));
        ValueAnimator valueAnimator2 = this.w0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.w0.setInterpolator(k93.f);
        this.w0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = uo6.M0(R.string.AppName, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = str;
        y50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final void l0() {
        zn9 adapter = this.N.getAdapter();
        boolean z = true;
        d72 d72Var = this.S;
        if (adapter != d72Var ? this.P.b() != 1 : !(d72Var.s.isEmpty() && d72Var.T.isEmpty())) {
            z = false;
        }
        this.d0.setVisibility(z ? 0 : 8);
        m0();
    }

    public final void m0() {
        View childAt;
        r62 r62Var = this.d0;
        if (r62Var.getVisibility() != 0 || (childAt = this.N.getChildAt(0)) == null) {
            return;
        }
        float translationY = r62Var.getTranslationY();
        this.e0 = (childAt.getTop() + (r62Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        r62Var.setTranslationY(translationY);
    }

    public final void n0() {
        c4b c4bVar = this.U;
        if (c4bVar == null || c4bVar.w()) {
            return;
        }
        c4bVar.setVisibility((this.x0 && (this.f0 || this.P.f.isEmpty())) ? 0 : 8);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    @Override // m42
    public final int r() {
        return 1;
    }

    @Override // m42
    public final boolean s() {
        w62 w62Var = this.P;
        if (w62Var.f.size() <= 0) {
            return false;
        }
        i0();
        v62 v62Var = (v62) pl4.n(1, w62Var.f);
        setHeaderTitle(v62Var.b);
        int topForScroll = getTopForScroll();
        File file = v62Var.a;
        if (file != null) {
            f0(file);
        } else {
            g0();
        }
        n0();
        this.T.g1(0, topForScroll);
        j0(2);
        return true;
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.o0 = z;
    }

    public void setDelegate(u62 u62Var) {
        this.i0 = u62Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.n0 = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // m42
    public final void x() {
        try {
            if (this.h0) {
                a.b.unregisterReceiver(this.v0);
                this.h0 = false;
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        this.d.k2.z(true);
        b4b F = this.d.k2.F();
        F.removeView(this.V);
        F.removeView(this.U);
    }
}
