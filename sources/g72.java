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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g72 extends o42 {
    public byte M;
    public final u62 N;
    public final u62 O;
    public final y62 P;
    public final y62 Q;
    public final mm4 R;
    public final f72 S;
    public final c62 T;
    public final c5b U;
    public final c5b V;
    public final pq4 W;
    public AnimatorSet a0;
    public final pt4 b0;
    public boolean c0;
    public final t62 d0;
    public float e0;
    public boolean f0;
    public File g0;
    public boolean h0;
    public w62 i0;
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

    public g72(int i, a52 a52Var, h8c h8cVar, Context context) {
        super(a52Var, h8cVar, context);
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
        y62 y62Var = new y62(this, context);
        this.P = y62Var;
        final byte b3 = 1;
        this.p0 = i == 1;
        byte b4 = 2;
        boolean z = i == 2;
        this.u0 = z;
        this.t0 = yxa.I0;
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
                            if (j <= pq7.v1(hwc.w0).r4.h1.f() * 1000) {
                                try {
                                    if (j2 <= pq7.v1(hwc.w0).r4.g1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        z62 z62Var = new z62();
                                        z62Var.b = file.getName();
                                        z62Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        z62Var.d = split.length > 1 ? split[split.length - 1] : "?";
                                        z62Var.c = cn.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            z62Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.P.h).add(z62Var);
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
                    tk4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) y62Var.h, new q62(this, (byte) 1));
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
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
        b5b E = this.d.k2.E();
        c5b a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new j40(this, b4);
        this.U = a;
        a.setSearchFieldHint(xo6.M0(2131745395, null));
        a.setContentDescription(xo6.M0(2131745395, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = l8c.d5;
        n9c.X(searchField, i2, h8cVar);
        n9c.v(searchField, i2, h8cVar);
        n9c.D(searchField, l8c.Ge, h8cVar);
        c5b a2 = E.a(6, this.t0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        this.V = a2;
        a2.setContentDescription(xo6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        pt4 pt4Var = new pt4(context, h8cVar);
        this.b0 = pt4Var;
        addView(pt4Var);
        t62 t62Var = new t62(this, context, pt4Var, h8cVar);
        this.d0 = t62Var;
        addView(t62Var, mgf.c(-1.0f, -1));
        t62Var.setVisibility(8);
        t62Var.setOnTouchListener(new juc((byte) 1));
        u62 u62Var = new u62(this, context, h8cVar, (byte) 0);
        this.O = u62Var;
        u62Var.setSectionsType(2);
        u62Var.setVerticalScrollBarEnabled(false);
        mm4 mm4Var = new mm4(cn.M(56.0f), 0, u62Var);
        this.R = mm4Var;
        u62Var.setLayoutManager(mm4Var);
        u62Var.setClipToPadding(false);
        y62 y62Var2 = new y62(this, context);
        this.Q = y62Var2;
        u62Var.setAdapter(y62Var2);
        addView(u62Var, mgf.c(-1.0f, -1));
        u62Var.setVisibility(8);
        u62 u62Var2 = new u62(this, context, h8cVar, (byte) 1);
        this.N = u62Var2;
        u62Var2.z1();
        setBlur3Capture(u62Var2);
        this.r = true;
        this.n = true;
        u62Var2.setSectionsType(2);
        u62Var2.setVerticalScrollBarEnabled(false);
        c62 c62Var = new c62(this, cn.M(56.0f) + this.d.W.c, u62Var2, b3);
        this.T = c62Var;
        u62Var2.setLayoutManager(c62Var);
        u62Var2.setClipToPadding(false);
        u62Var2.setAdapter(this.P);
        addView(u62Var2, mgf.c(-1.0f, -1));
        this.S = new f72(this, context);
        u62Var2.setOnScrollListener(new x(this, (byte) 21));
        u62Var2.setOnItemClickListener(new io9(this) { // from class: p62
            public final /* synthetic */ g72 b;

            {
                this.b = this;
            }

            @Override // io9
            public final void d(int i3, View view) {
                byte b5 = b;
                g72 g72Var = this.b;
                switch (b5) {
                    case 0:
                        g72Var.e0(i3, view);
                        break;
                    default:
                        pq4 pq4Var = g72Var.W;
                        pq4Var.P0(true);
                        f72 f72Var = g72Var.S;
                        ArrayList arrayList = pq4Var.i3;
                        nq4 nq4Var = arrayList.isEmpty() ? pq4.n3[i3] : (nq4) arrayList.get(i3);
                        a52 a52Var2 = f72Var.b0.d;
                        ArrayList arrayList2 = f72Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (nq4Var.b((nq4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(nq4Var);
                        a52Var2.k2.setSearchFilter(nq4Var);
                        a52Var2.k2.setSearchFieldText("");
                        f72Var.a0(null, null, true);
                        break;
                }
            }
        });
        u62Var2.setOnItemLongClickListener(new af1((Object) this, (byte) 17));
        pq4 pq4Var = new pq4(context, h8cVar);
        this.W = pq4Var;
        pq4Var.setOnItemClickListener(new io9(this) { // from class: p62
            public final /* synthetic */ g72 b;

            {
                this.b = this;
            }

            @Override // io9
            public final void d(int i3, View view) {
                byte b5 = b3;
                g72 g72Var = this.b;
                switch (b5) {
                    case 0:
                        g72Var.e0(i3, view);
                        break;
                    default:
                        pq4 pq4Var2 = g72Var.W;
                        pq4Var2.P0(true);
                        f72 f72Var = g72Var.S;
                        ArrayList arrayList = pq4Var2.i3;
                        nq4 nq4Var = arrayList.isEmpty() ? pq4.n3[i3] : (nq4) arrayList.get(i3);
                        a52 a52Var2 = f72Var.b0.d;
                        ArrayList arrayList2 = f72Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (nq4Var.b((nq4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(nq4Var);
                        a52Var2.k2.setSearchFilter(nq4Var);
                        a52Var2.k2.setSearchFieldText("");
                        f72Var.a0(null, null, true);
                        break;
                }
            }
        });
        n9c.h(l8c.b5, h8cVar, pq4Var);
        addView(pq4Var, mgf.e(-1, 44, 48));
        pq4Var.setTranslationY(-cn.M(44.0f));
        pq4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        u62 u62Var = this.N;
        View childAt = u62Var.getChildAt(0);
        vp9 J = u62Var.J(childAt);
        int i = -u62Var.getPaddingTop();
        return (J == null || J.b() != 0) ? i : childAt.getTop() + i;
    }

    @Override // o42
    public final void B(boolean z) {
        this.x0 = z;
        this.V.setVisibility(z ? 0 : 8);
        if (z) {
            n0();
        } else {
            this.U.setVisibility(8);
        }
    }

    @Override // o42
    public final void J(int i) {
        if (i == 6) {
            yxa.I0 = !yxa.I0;
            SharedPreferences.Editor edit = pq7.f1().edit();
            edit.putBoolean("sortFilesByName", yxa.I0);
            edit.apply();
            this.t0 = yxa.I0;
            y62 y62Var = this.P;
            Collections.sort((ArrayList) y62Var.h, new q62(this, (byte) 1));
            if (this.g0 != null) {
                Collections.sort(y62Var.e, new q62(this, (byte) 0));
            }
            y62Var.f();
            this.V.setIcon(this.t0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        }
    }

    @Override // o42
    public final void M(int i, int i2) {
        int M;
        a52 a52Var = this.d;
        v4b v4bVar = a52Var.k2;
        j42 j42Var = a52Var.B2;
        boolean z = v4bVar.Q || j42Var.J() > cn.M(20.0f);
        a52Var.M = !z;
        if (z || j42Var.J() > cn.M(20.0f)) {
            M = cn.M(56.0f);
        } else {
            M = (a52Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - cn.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        }
        this.N.y1(0, M + a52Var.W.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.W.getLayoutParams()).topMargin = a52Var.N0() + a52Var.W.c;
    }

    @Override // o42
    public final void N() {
        y62 y62Var = this.P;
        if (y62Var != null) {
            y62Var.f();
        }
        f72 f72Var = this.S;
        if (f72Var != null) {
            f72Var.f();
        }
    }

    @Override // o42
    public final void T(o42 o42Var) {
        this.j0.clear();
        this.l0.clear();
        this.S.V.clear();
        this.k0.clear();
        this.P.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(xo6.M0(2131745210, null));
        this.T.g1(0, 0);
    }

    @Override // o42
    public final void V() {
        this.N.E0(0);
    }

    @Override // o42
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.j0.size();
        HashMap hashMap = this.l0;
        if ((size == 0 && hashMap.size() == 0) || this.i0 == null || this.c0) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((fi7) hashMap.get((op4) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList(this.k0);
        a52 a52Var = this.d;
        CharSequence[] charSequenceArr = {a52Var.i0().getText()};
        final ArrayList Z = x57.e0(a52Var.Q2).Z(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return el.Y(a52Var.Q2, a52Var.j0(), a52Var.e0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new kyc() { // from class: o62
            @Override // kyc
            public final void a(Object obj) {
                g72 g72Var = g72.this;
                g72Var.c0 = true;
                g72Var.i0.m(arrayList2, charSequence, Z, arrayList, z, i, j, z2, ((Long) obj).longValue());
                g72Var.d.V(true);
            }
        }, 0L);
    }

    @Override // o42
    public final boolean Z() {
        return false;
    }

    public final void c0(File file) {
        File[] listFiles = file.listFiles();
        File k = ok4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    z62 z62Var = new z62();
                    z62Var.b = file2.getName();
                    z62Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    z62Var.d = split.length > 1 ? split[split.length - 1] : "?";
                    z62Var.c = cn.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        z62Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.P.h).add(z62Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ok4.F(file));
        if (file.length() == 0 || mimeTypeFromExtension == null || !j4a.i.contains(mimeTypeFromExtension)) {
            new d61(this.d.b, null).u(xo6.a0("InvalidFormatError", null, 2131748820, new Object[0]), xo6.M0(2131751026, null), null).j();
            return false;
        }
        if (file.length() > pq7.v1(hwc.w0).r4.g1.f()) {
            new d61(this.d.b, null).u(xo6.a0("TooLargeError", null, 2131743487, new Object[0]), xo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(pq7.v1(hwc.w0).r4.g1.f() / 1024)), null).j();
            return false;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception unused) {
            i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i <= pq7.v1(hwc.w0).r4.h1.f() * 1000) {
            return true;
        }
        new d61(this.d.b, null).u(xo6.a0("TooLongError", null, 2131743486, new Object[0]), xo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(pq7.v1(hwc.w0).r4.h1.f())), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        int i2;
        zo9 adapter = this.N.getAdapter();
        y62 y62Var = this.P;
        if (adapter == y62Var) {
            O = y62Var.E(i);
        } else {
            f72 f72Var = this.S;
            O = f72Var.O(f72Var.S(i), f72Var.Q(i));
        }
        if (!(O instanceof z62)) {
            h0(view, O);
            return;
        }
        z62 z62Var = (z62) O;
        File file = z62Var.f;
        boolean isExternalStorageManager = Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : false;
        byte b = 8;
        if (!g41.b && (((i2 = z62Var.a) == R.drawable.files_storage || i2 == R.drawable.files_internal) && !isExternalStorageManager)) {
            a52 a52Var = this.d;
            j42 j42Var = a52Var.B2;
            h8c h8cVar = a52Var.a;
            int i3 = a52Var.Q2;
            if (a52Var.O2 == null || a52Var.O0 - a52Var.P0 >= 0) {
                this.i0.E();
                return;
            } else if (pq7.v1(i3).R3() || pq7.v1(i3).r4.w1.f() <= a52Var.P0) {
                xyb.v(null, 2131743486, new d61(j42Var, h8cVar), h8cVar);
                return;
            } else {
                new d61(j42Var, h8cVar).f(pq7.v1(i3).r4.w1.f(), new ut0(a52Var, b)).j();
                return;
            }
        }
        if (file != null) {
            if (!file.isDirectory()) {
                h0(view, z62Var);
                return;
            }
            x62 x62Var = new x62();
            View childAt = this.N.getChildAt(0);
            vp9 J = this.N.J(childAt);
            if (J != null) {
                J.b();
                childAt.getTop();
                x62Var.a = this.g0;
                x62Var.b = getHeaderTitle() != null ? getHeaderTitle().toString() : null;
                i0();
                this.P.f.add(x62Var);
                if (!f0(file)) {
                    this.P.f.remove(x62Var);
                    return;
                } else {
                    j0(1);
                    setHeaderTitle(z62Var.b);
                    return;
                }
            }
            return;
        }
        int i4 = z62Var.a;
        if (i4 == R.drawable.files_gallery) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            e eVar = this.d.n1;
            yx1 yx1Var = eVar instanceof yx1 ? (yx1) eVar : null;
            fr frVar = new fr((byte) 5);
            frVar.q(x35.n != null ? x35.n.d : null, new b02(b));
            gq8 gq8Var = new gq8(0, (q17) frVar.f, hashMap, arrayList, 0, yx1Var != null, yx1Var, false);
            gq8Var.p0 = true;
            gq8Var.w0 = new bb7(this, hashMap, arrayList);
            gq8Var.r0(this.n0, false);
            e eVar2 = this.d.n1;
            if (eVar2 != null) {
                eVar2.presentFragment(gq8Var);
            } else {
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(gq8Var);
                }
            }
            this.d.V(true);
            return;
        }
        if (i4 == R.drawable.files_music) {
            w62 w62Var = this.i0;
            if (w62Var != null) {
                w62Var.Y();
                return;
            }
            return;
        }
        int topForScroll = getTopForScroll();
        i0();
        x62 x62Var2 = (x62) rl4.n(1, this.P.f);
        setHeaderTitle(x62Var2.b);
        File file2 = x62Var2.a;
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
        y62 y62Var;
        this.f0 = false;
        boolean canRead = file.canRead();
        u62 u62Var = this.N;
        String str = null;
        y62 y62Var2 = this.P;
        if (!canRead) {
            if ((!file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) && !file.getAbsolutePath().startsWith("/sdcard") && !file.getAbsolutePath().startsWith("/mnt/sdcard")) || Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro")) {
                k0(xo6.M0(2131754706, null));
                return false;
            }
            this.g0 = file;
            y62Var2.e.clear();
            Environment.getExternalStorageState();
            cn.y(u62Var);
            this.m0 = true;
            y62Var2.f();
            return true;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(xo6.M0(2131743325, null));
                return false;
            }
            this.g0 = file;
            ArrayList arrayList = y62Var2.e;
            ArrayList arrayList2 = y62Var2.f;
            ArrayList arrayList3 = y62Var2.e;
            arrayList.clear();
            File k = ok4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    y62Var = y62Var2;
                } else {
                    z62 z62Var = new z62();
                    z62Var.b = file3.getName();
                    z62Var.f = file3;
                    if (file3.isDirectory()) {
                        z62Var.a = R.drawable.files_folder;
                        z62Var.c = xo6.M0(2131750603, str);
                        y62Var = y62Var2;
                    } else {
                        this.f0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        z62Var.d = split.length > 1 ? split[split.length - 1] : "?";
                        y62Var = y62Var2;
                        z62Var.c = cn.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            z62Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(z62Var);
                }
                i++;
                y62Var2 = y62Var;
                str = null;
            }
            y62 y62Var3 = y62Var2;
            z62 z62Var2 = new z62();
            z62Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((x62) y50.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    z62Var2.c = xo6.M0(2131750603, null);
                } else {
                    z62Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                z62Var2.c = xo6.M0(2131750603, null);
            }
            z62Var2.a = R.drawable.files_folder;
            z62Var2.f = file2;
            arrayList3.add(0, z62Var2);
            if (this.g0 != null) {
                Collections.sort(y62Var3.e, new q62(this, (byte) 0));
            }
            n0();
            cn.y(u62Var);
            this.m0 = true;
            int topForScroll = getTopForScroll();
            y62Var3.f();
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
        a52 a52Var;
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
            z62 z62Var = new z62();
            if (Environment.isExternalStorageRemovable()) {
                z62Var.b = xo6.M0(2131745399, null);
                z62Var.a = R.drawable.files_internal;
                z62Var.c = xo6.M0(2131750779, null);
            } else {
                z62Var.b = xo6.M0(2131748827, null);
                z62Var.a = R.drawable.files_storage;
                z62Var.c = xo6.M0(2131748829, null);
            }
            z62Var.f = Environment.getExternalStorageDirectory();
            this.P.e.add(z62Var);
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
                            if (g41.a) {
                                tk4.b(readLine);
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
                                    z62 z62Var2 = new z62();
                                    if (nextToken.toLowerCase().contains("sd")) {
                                        z62Var2.b = xo6.M0(2131745399, null);
                                    } else {
                                        z62Var2.b = xo6.M0(2131750778, null);
                                    }
                                    z62Var2.c = xo6.M0(2131750779, null);
                                    z62Var2.a = R.drawable.files_internal;
                                    z62Var2.f = new File(nextToken);
                                    this.P.e.add(z62Var2);
                                } catch (Exception e2) {
                                    tk4.g(e2, true);
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    tk4.g(e, true);
                }
                try {
                    break;
                } catch (Exception e4) {
                    tk4.g(e4, true);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e5) {
                        tk4.g(e5, true);
                    }
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            File file = new File(a.b.getExternalFilesDir(null), "Telegram");
            if (file.exists()) {
                z62 z62Var3 = new z62();
                z62Var3.b = "Telegram";
                z62Var3.c = xo6.M0(2131754194, null);
                z62Var3.a = R.drawable.files_folder;
                z62Var3.f = file;
                this.P.e.add(z62Var3);
            }
        } catch (Exception e6) {
            tk4.g(e6, true);
        }
        if (!this.u0 && ((a52Var = this.d) == null || !a52Var.L0)) {
            z62 z62Var4 = new z62();
            z62Var4.b = xo6.M0(2131750365, null);
            z62Var4.c = xo6.M0(2131750358, null);
            z62Var4.a = R.drawable.files_gallery;
            z62Var4.f = null;
            this.P.e.add(z62Var4);
        }
        if (this.p0) {
            z62 z62Var5 = new z62();
            z62Var5.b = xo6.M0(2131753905, null);
            z62Var5.c = xo6.M0(2131747946, null);
            z62Var5.a = R.drawable.files_music;
            z62Var5.f = null;
            this.P.e.add(z62Var5);
        }
        if (!((ArrayList) this.P.h).isEmpty()) {
            this.f0 = true;
        }
        cn.y(this.N);
        this.m0 = true;
        this.P.f();
    }

    @Override // o42
    public int getButtonsHideOffset() {
        return cn.M(62.0f);
    }

    @Override // o42
    public int getCurrentItemTop() {
        u62 u62Var = this.N;
        if (u62Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = u62Var.getChildAt(0);
        eo9 eo9Var = (eo9) u62Var.J(childAt);
        int y = ((((int) childAt.getY()) - this.d.W.c) - cn.M(4.0f)) - cn.M(8.0f);
        if (y > 0 && eo9Var != null && eo9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || eo9Var == null || eo9Var.b() != 0) {
            y = i;
        }
        return cn.M(13.0f) + y;
    }

    @Override // o42
    public int getFirstOffset() {
        return cn.M(5.0f) + getListTopPadding();
    }

    @Override // o42
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // o42
    public int getSelectedItemsCount() {
        return this.l0.size() + this.j0.size();
    }

    @Override // o42
    public ArrayList<p9c> getThemeDescriptions() {
        ArrayList<p9c> arrayList = new ArrayList<>();
        arrayList.add(new p9c(this.U.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.d5));
        int i = l8c.u5;
        u62 u62Var = this.N;
        arrayList.add(new p9c(u62Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(u62Var, 32, new Class[]{qva.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.V6));
        arrayList.add(new p9c(u62Var, 48, new Class[]{qva.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.U6));
        arrayList.add(new p9c(u62Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.c6));
        arrayList.add(new p9c(u62Var, 0, new Class[]{View.class}, l8c.h0, (Drawable[]) null, (o9c) null, l8c.X6));
        arrayList.add(new p9c(u62Var, 4, new Class[]{aya.class}, new String[]{"nameTextView"}, (Drawable[]) null, (o9c) null, l8c.A6));
        arrayList.add(new p9c(u62Var, 4, new Class[]{aya.class}, new String[]{"dateTextView"}, (Drawable[]) null, (o9c) null, l8c.u6));
        arrayList.add(new p9c(u62Var, TLObject.FLAG_13, new Class[]{aya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.c7));
        arrayList.add(new p9c(u62Var, TLObject.FLAG_14, new Class[]{aya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.e7));
        arrayList.add(new p9c(u62Var, 8, new Class[]{aya.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (o9c) null, l8c.ij));
        arrayList.add(new p9c(u62Var, 40, new Class[]{aya.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (o9c) null, l8c.jj));
        arrayList.add(new p9c(u62Var, 4, new Class[]{aya.class}, new String[]{"extTextView"}, (Drawable[]) null, (o9c) null, l8c.kj));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h0(View view, Object obj) {
        boolean z;
        boolean z2 = obj instanceof z62;
        ArrayList arrayList = this.k0;
        a52 a52Var = this.d;
        HashMap hashMap = this.j0;
        HashMap hashMap2 = this.l0;
        boolean z3 = false;
        if (!z2) {
            if (obj instanceof fi7) {
                fi7 fi7Var = (fi7) obj;
                op4 op4Var = new op4(fi7Var.i1(), fi7.E0(fi7Var.k));
                if (hashMap2.containsKey(op4Var)) {
                    hashMap2.remove(op4Var);
                } else if (hashMap2.size() < 100) {
                    hashMap2.put(op4Var, fi7Var);
                    z3 = true;
                }
                z = z3;
                if (a52Var.L0) {
                }
            }
            return false;
        }
        z62 z62Var = (z62) obj;
        File file = z62Var.f;
        if (file != null && !file.isDirectory()) {
            String absolutePath = z62Var.f.getAbsolutePath();
            if (hashMap.containsKey(absolutePath)) {
                hashMap.remove(absolutePath);
                arrayList.remove(absolutePath);
                z = false;
            } else {
                if (!z62Var.f.canRead()) {
                    k0(xo6.M0(2131754706, null));
                    return false;
                }
                if (this.o0 && z62Var.e == null) {
                    k0(xo6.a0("PassportUploadNotImage", null, 2131747012, new Object[0]));
                    return false;
                }
                if ((z62Var.f.length() > 2097152000 && !hwc.h(hwc.w0).p()) || z62Var.f.length() > 4194304000L) {
                    rh6 rh6Var = new rh6(6, hwc.w0, null, a52Var.b.getContext(), a52Var.n1);
                    rh6Var.H2 = true;
                    rh6Var.s1();
                    rh6Var.show();
                    return false;
                }
                if (this.n0 >= 0) {
                    int size = hashMap.size();
                    int i = this.n0;
                    if (size >= i) {
                        k0(xo6.a0("PassportUploadMaxReached", null, 2131747013, xo6.G(i, "Files", new Object[0])));
                        return false;
                    }
                }
                if ((!this.u0 || d0(z62Var.f)) && z62Var.f.length() != 0) {
                    boolean z4 = a52Var.f2;
                    hashMap.put(absolutePath, z62Var);
                    arrayList.add(absolutePath);
                    z = true;
                }
            }
            this.m0 = false;
            if (a52Var.L0) {
                if (view instanceof aya) {
                    ((aya) view).b(z, true);
                }
                a52Var.m1(z ? 1 : 2);
                return true;
            }
            if ((!hashMap.isEmpty() || !hashMap2.isEmpty()) && this.i0 != null && !this.c0) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = hashMap2.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((fi7) hashMap2.get((op4) it.next()));
                }
                this.i0.m(new ArrayList(arrayList), null, null, arrayList2, false, 0, 0L, false, 0L);
            }
            return true;
        }
        return false;
    }

    @Override // o42
    public final void i() {
        c5b c5bVar = this.U;
        if (c5bVar != null) {
            try {
                if (c5bVar.getSearchField() != null) {
                    c5bVar.getSearchField().setCursorColor(l8c.u0(l8c.d5, this.c));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        y62 y62Var = this.Q;
        y62Var.f.clear();
        ArrayList arrayList = y62Var.f;
        y62 y62Var2 = this.P;
        arrayList.addAll(y62Var2.f);
        ArrayList arrayList2 = y62Var.e;
        arrayList2.clear();
        arrayList2.addAll(y62Var2.e);
        ArrayList arrayList3 = (ArrayList) y62Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) y62Var2.h);
        y62Var.f();
        u62 u62Var = this.O;
        u62Var.setVisibility(0);
        u62 u62Var2 = this.N;
        u62Var.setPadding(u62Var2.getPaddingLeft(), u62Var2.getPaddingTop(), u62Var2.getPaddingRight(), u62Var2.getPaddingBottom());
        c62 c62Var = this.T;
        int K0 = c62Var.K0();
        if (K0 < 0 || (m = c62Var.m(K0)) == null) {
            return;
        }
        this.R.g1(K0, m.getTop() - u62Var.getPaddingTop());
    }

    @Override // o42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.d0);
        u62 u62Var = this.O;
        int indexOfChild = indexOfChild(u62Var);
        u62 u62Var2 = this.N;
        if (indexOfChild < indexOfChild(u62Var2)) {
            arrayList.add(u62Var);
            arrayList.add(u62Var2);
        } else {
            arrayList.add(u62Var2);
            arrayList.add(u62Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(final int i) {
        u62 u62Var;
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
            u62Var = this.N;
            if (i2 >= childCount) {
                i2 = 0;
                break;
            } else if (getChildAt(i2) == u62Var) {
                break;
            } else {
                i2++;
            }
        }
        u62 u62Var2 = this.O;
        if (i == 1) {
            M = cn.M(150.0f);
            u62Var2.setAlpha(1.0f);
            u62Var2.setScaleX(1.0f);
            u62Var2.setScaleY(1.0f);
            u62Var2.setTranslationX(0.0f);
            removeView(u62Var2);
            addView(u62Var2, i2);
            u62Var2.setVisibility(0);
            u62Var.setTranslationX(M);
            u62Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.w0 = ofFloat;
        } else {
            M = cn.M(150.0f);
            u62Var.setAlpha(0.0f);
            u62Var.setScaleX(0.95f);
            u62Var.setScaleY(0.95f);
            u62Var2.setScaleX(1.0f);
            u62Var2.setScaleY(1.0f);
            u62Var2.setTranslationX(0.0f);
            u62Var2.setAlpha(1.0f);
            removeView(u62Var2);
            addView(u62Var2, i2 + 1);
            u62Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: r62
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                g72 g72Var = g72.this;
                u62 u62Var3 = g72Var.N;
                u62 u62Var4 = g72Var.O;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    u62Var3.setTranslationX(f);
                    u62Var3.setAlpha(1.0f - floatValue);
                    u62Var3.invalidate();
                    u62Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    u62Var4.setScaleX(f2);
                    u62Var4.setScaleY(f2);
                    return;
                }
                u62Var4.setTranslationX(f);
                u62Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                u62Var4.invalidate();
                u62Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                u62Var3.setScaleX(f3);
                u62Var3.setScaleY(f3);
                u62Var4.invalidate();
            }
        });
        this.w0.addListener(new q01(this, (byte) 19));
        ValueAnimator valueAnimator2 = this.w0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.w0.setInterpolator(m93.f);
        this.w0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = xo6.M0(R.string.AppName, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = str;
        y50.v(null, 2131747393, alertDialog$Builder, null);
    }

    public final void l0() {
        zo9 adapter = this.N.getAdapter();
        boolean z = true;
        f72 f72Var = this.S;
        if (adapter != f72Var ? this.P.b() != 1 : !(f72Var.s.isEmpty() && f72Var.T.isEmpty())) {
            z = false;
        }
        this.d0.setVisibility(z ? 0 : 8);
        m0();
    }

    public final void m0() {
        View childAt;
        t62 t62Var = this.d0;
        if (t62Var.getVisibility() != 0 || (childAt = this.N.getChildAt(0)) == null) {
            return;
        }
        float translationY = t62Var.getTranslationY();
        this.e0 = (childAt.getTop() + (t62Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        t62Var.setTranslationY(translationY);
    }

    public final void n0() {
        c5b c5bVar = this.U;
        if (c5bVar == null || c5bVar.w()) {
            return;
        }
        c5bVar.setVisibility((this.x0 && (this.f0 || this.P.f.isEmpty())) ? 0 : 8);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    @Override // o42
    public final int r() {
        return 1;
    }

    @Override // o42
    public final boolean s() {
        y62 y62Var = this.P;
        if (y62Var.f.size() <= 0) {
            return false;
        }
        i0();
        x62 x62Var = (x62) rl4.n(1, y62Var.f);
        setHeaderTitle(x62Var.b);
        int topForScroll = getTopForScroll();
        File file = x62Var.a;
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

    public void setDelegate(w62 w62Var) {
        this.i0 = w62Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.n0 = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // o42
    public final void x() {
        try {
            if (this.h0) {
                a.b.unregisterReceiver(this.v0);
                this.h0 = false;
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        this.d.k2.y(true);
        b5b E = this.d.k2.E();
        E.removeView(this.V);
        E.removeView(this.U);
    }
}
