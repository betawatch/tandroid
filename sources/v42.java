// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.Point;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v42 extends g22 {
    public final u42 E;
    public final r32 F;
    public final r7 G;
    public final r7 H;
    public final xi4 I;
    public AnimatorSet J;
    public final xl4 K;
    public boolean L;
    public final i42 M;
    public float N;
    public boolean O;
    public File P;
    public boolean Q;
    public l42 R;
    public final HashMap S;
    public final ArrayList T;
    public final HashMap U;
    public boolean V;
    public int W;
    public boolean a0;
    public final boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public final al f0;
    public ValueAnimator g0;
    public byte n;
    public final j42 r;
    public final j42 s;
    public final n42 w;
    public final n42 x;
    public final we4 y;

    public v42(int i, o22 o22Var, wqb wqbVar, Context context) {
        super(o22Var, wqbVar, context);
        Cursor cursor;
        final byte b = 0;
        this.Q = false;
        this.S = new HashMap();
        this.T = new ArrayList();
        this.U = new HashMap();
        this.W = -1;
        int i2 = 3;
        this.f0 = new al(this, (byte) 3);
        n42 n42Var = new n42(this, context);
        this.w = n42Var;
        final byte b2 = 1;
        this.b0 = i == 1;
        byte b3 = 2;
        boolean z = i == 2;
        this.e0 = z;
        this.d0 = rha.I0;
        try {
            if (z) {
                try {
                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "duration", "_size", "mime_type"}, "is_music != 0", null, "date_added DESC");
                    while (query.moveToNext()) {
                        try {
                            File file = new File(query.getString(1));
                            long j = query.getLong(2);
                            long j2 = query.getLong(i2);
                            String string = query.getString(4);
                            cursor = query;
                            if (j <= ye7.t1(aec.t0).m4.a1.f() * 1000) {
                                try {
                                    if (j2 <= ye7.t1(aec.t0).m4.Z0.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        o42 o42Var = new o42();
                                        o42Var.b = file.getName();
                                        o42Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        o42Var.d = split.length > 1 ? split[split.length - 1] : "?";
                                        o42Var.c = hm.i0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            o42Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.w.h).add(o42Var);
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
                            i2 = 3;
                        } catch (Throwable th4) {
                            th = th4;
                            cursor = query;
                        }
                    }
                    query.close();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            } else {
                O(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) n42Var.h, new f42(this, (byte) 1));
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
        this.c0 = false;
        if (!this.Q) {
            this.Q = true;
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
                a.b.registerReceiver(this.f0, intentFilter, 4);
            } else {
                a.b.registerReceiver(this.f0, intentFilter);
            }
        }
        r6 u = this.b.U2.u();
        r7 a = u.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new q20(this, b3);
        this.G = a;
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        a.setContentDescription(nd6.M0(2131745532, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i3 = brb.j5;
        asb.X(searchField, i3, wqbVar);
        asb.v(searchField, i3, wqbVar);
        asb.D(searchField, brb.Me, wqbVar);
        r7 a2 = u.a(6, this.d0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        this.H = a2;
        a2.setContentDescription(nd6.M0(2131754887, null));
        xl4 xl4Var = new xl4(context, wqbVar);
        this.K = xl4Var;
        addView(xl4Var);
        i42 i42Var = new i42(this, context, xl4Var, wqbVar);
        this.M = i42Var;
        addView(i42Var, dve.c(-1.0f, -1));
        i42Var.setVisibility(8);
        i42Var.setOnTouchListener(new a12((byte) 1));
        j42 j42Var = new j42(this, context, wqbVar, (byte) 0);
        this.s = j42Var;
        j42Var.setSectionsType(2);
        j42Var.setVerticalScrollBarEnabled(false);
        we4 we4Var = new we4(hm.L(56.0f), 0, j42Var);
        this.y = we4Var;
        j42Var.setLayoutManager(we4Var);
        j42Var.setClipToPadding(false);
        n42 n42Var2 = new n42(this, context);
        this.x = n42Var2;
        j42Var.setAdapter(n42Var2);
        addView(j42Var, dve.c(-1.0f, -1));
        j42Var.setVisibility(8);
        j42 j42Var2 = new j42(this, context, wqbVar, (byte) 1);
        this.r = j42Var2;
        j42Var2.t1();
        setBlur3Capture(j42Var2);
        this.d = j42Var2;
        this.h = true;
        this.f = true;
        j42Var2.setSectionsType(2);
        j42Var2.setVerticalScrollBarEnabled(false);
        r32 r32Var = new r32(this, hm.L(56.0f) + hm.m, j42Var2, b2);
        this.F = r32Var;
        j42Var2.setLayoutManager(r32Var);
        j42Var2.setClipToPadding(false);
        j42Var2.setAdapter(this.w);
        addView(j42Var2, dve.c(-1.0f, -1));
        this.E = new u42(this, context);
        j42Var2.setOnScrollListener(new y(this, (byte) 20));
        j42Var2.setOnItemClickListener(new i99(this) { // from class: e42
            public final /* synthetic */ v42 b;

            {
                this.b = this;
            }

            @Override // i99
            public final void d(int i4, View view) {
                byte b4 = b;
                v42 v42Var = this.b;
                switch (b4) {
                    case 0:
                        v42Var.Q(i4, view);
                        break;
                    default:
                        xi4 xi4Var = v42Var.I;
                        xi4Var.K0(true);
                        u42 u42Var = v42Var.E;
                        ArrayList arrayList = xi4Var.f3;
                        vi4 vi4Var = arrayList.isEmpty() ? xi4.k3[i4] : (vi4) arrayList.get(i4);
                        o22 o22Var2 = u42Var.Y.b;
                        ArrayList arrayList2 = u42Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                if (vi4Var.b((vi4) arrayList2.get(i5))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(vi4Var);
                        o22Var2.U2.setSearchFilter(vi4Var);
                        o22Var2.U2.setSearchFieldText("");
                        u42Var.a0(null, null, true);
                        break;
                }
            }
        });
        j42Var2.setOnItemLongClickListener(new yc1((Object) this, (byte) 18));
        xi4 xi4Var = new xi4(context, wqbVar);
        this.I = xi4Var;
        xi4Var.setOnItemClickListener(new i99(this) { // from class: e42
            public final /* synthetic */ v42 b;

            {
                this.b = this;
            }

            @Override // i99
            public final void d(int i4, View view) {
                byte b4 = b2;
                v42 v42Var = this.b;
                switch (b4) {
                    case 0:
                        v42Var.Q(i4, view);
                        break;
                    default:
                        xi4 xi4Var2 = v42Var.I;
                        xi4Var2.K0(true);
                        u42 u42Var = v42Var.E;
                        ArrayList arrayList = xi4Var2.f3;
                        vi4 vi4Var = arrayList.isEmpty() ? xi4.k3[i4] : (vi4) arrayList.get(i4);
                        o22 o22Var2 = u42Var.Y.b;
                        ArrayList arrayList2 = u42Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                if (vi4Var.b((vi4) arrayList2.get(i5))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(vi4Var);
                        o22Var2.U2.setSearchFilter(vi4Var);
                        o22Var2.U2.setSearchFieldText("");
                        u42Var.a0(null, null, true);
                        break;
                }
            }
        });
        asb.h(brb.h5, wqbVar, xi4Var);
        addView(xi4Var, dve.e(-1, 44, 48));
        xi4Var.setTranslationY(-hm.L(44.0f));
        xi4Var.setVisibility(4);
        S();
        a0();
        Y();
    }

    private int getTopForScroll() {
        j42 j42Var = this.r;
        View childAt = j42Var.getChildAt(0);
        xa9 H = j42Var.H(childAt);
        int i = -j42Var.getPaddingTop();
        return (H == null || H.b() != 0) ? i : childAt.getTop() + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    @Override // g22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int L;
        int i3;
        o22 o22Var = this.b;
        if (o22Var.U2.o0 || o22Var.o3.Q() > hm.L(20.0f)) {
            L = hm.L(56.0f);
            o22Var.r0 = false;
        } else {
            if (!hm.O1()) {
                Point point = hm.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    L = i3 - hm.L(1.0f);
                    if (L < 0) {
                        L = 0;
                    }
                    o22Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            L = i3 - hm.L(1.0f);
            if (L < 0) {
            }
            o22Var.r0 = true;
        }
        this.r.s1(0, L + hm.m, 0, this.e);
        ((FrameLayout.LayoutParams) this.I.getLayoutParams()).topMargin = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
    }

    @Override // g22
    public final void D() {
        n42 n42Var = this.w;
        if (n42Var != null) {
            n42Var.f();
        }
        u42 u42Var = this.E;
        if (u42Var != null) {
            u42Var.f();
        }
    }

    @Override // g22
    public final void H(g22 g22Var) {
        this.S.clear();
        this.U.clear();
        this.E.S.clear();
        this.T.clear();
        this.w.f.clear();
        S();
        a0();
        Y();
        this.b.U2.setTitle(nd6.M0(2131745353, null));
        this.H.setVisibility(0);
        this.F.g1(0, 0);
    }

    @Override // g22
    public final void J() {
        this.r.A0(0);
    }

    @Override // g22
    public final boolean K(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.S.size();
        HashMap hashMap = this.U;
        if ((size == 0 && hashMap.size() == 0) || this.R == null || this.L) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((s67) hashMap.get((wh4) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList(this.T);
        o22 o22Var = this.b;
        CharSequence[] charSequenceArr = {o22Var.V0().getText()};
        final ArrayList Y = iu6.d0(o22Var.G3).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return jk.Y(o22Var.G3, o22Var.W0(), o22Var.S0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new rfc() { // from class: d42
            @Override // rfc
            public final void a(Object obj) {
                v42 v42Var = v42.this;
                v42Var.L = true;
                v42Var.R.k(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                v42Var.b.a(true);
            }
        }, 0L);
    }

    public final void O(File file) {
        File[] listFiles = file.listFiles();
        File j = ad4.j(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    O(file2);
                } else if (!file2.equals(j)) {
                    o42 o42Var = new o42();
                    o42Var.b = file2.getName();
                    o42Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    o42Var.d = split.length > 1 ? split[split.length - 1] : "?";
                    o42Var.c = hm.i0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        o42Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.w.h).add(o42Var);
                }
            }
        }
    }

    public final boolean P(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ad4.D(file));
        if (file.length() == 0 || mimeTypeFromExtension == null || !qp9.i.contains(mimeTypeFromExtension)) {
            new d41(this.b.c, null).u(nd6.a0("InvalidFormatError", null, 2131748903, new Object[0]), nd6.M0(2131751036, null), null).j();
            return false;
        }
        if (file.length() > ye7.t1(aec.t0).m4.Z0.f()) {
            new d41(this.b.c, null).u(nd6.a0("TooLargeError", null, 2131743664, new Object[0]), nd6.a0("ErrorRingtoneSizeTooBig", null, 2131751035, Integer.valueOf(ye7.t1(aec.t0).m4.Z0.f() / 1024)), null).j();
            return false;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception unused) {
            i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i <= ye7.t1(aec.t0).m4.a1.f() * 1000) {
            return true;
        }
        new d41(this.b.c, null).u(nd6.a0("TooLongError", null, 2131743663, new Object[0]), nd6.a0("ErrorRingtoneDurationTooLong", null, 2131751037, Integer.valueOf(ye7.t1(aec.t0).m4.a1.f())), null).j();
        return false;
    }

    public final void Q(int i, View view) {
        Object O;
        int i2;
        aa9 adapter = this.r.getAdapter();
        n42 n42Var = this.w;
        if (adapter == n42Var) {
            O = n42Var.E(i);
        } else {
            u42 u42Var = this.E;
            O = u42Var.O(u42Var.S(i), u42Var.Q(i));
        }
        if (!(O instanceof o42)) {
            T(view, O);
            return;
        }
        o42 o42Var = (o42) O;
        File file = o42Var.f;
        boolean isExternalStorageManager = Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : false;
        if (!f21.b && (((i2 = o42Var.a) == R.drawable.files_storage || i2 == R.drawable.files_internal) && !isExternalStorageManager)) {
            o22 o22Var = this.b;
            b22 b22Var = o22Var.o3;
            int i3 = o22Var.G3;
            if (o22Var.E3 == null || o22Var.E1 - o22Var.F1 >= 0) {
                this.R.y();
                return;
            } else if (ye7.t1(i3).N3() || ye7.t1(i3).m4.p1.f() <= o22Var.F1) {
                new d41(b22Var, o22Var.J0).t(nd6.M0(2131743663, null), o22Var.J0).j();
                return;
            } else {
                new d41(b22Var, o22Var.J0).f(ye7.t1(i3).m4.p1.f(), new vr0(o22Var, (byte) 5)).j();
                return;
            }
        }
        if (file != null) {
            if (!file.isDirectory()) {
                T(view, o42Var);
                return;
            }
            m42 m42Var = new m42();
            View childAt = this.r.getChildAt(0);
            xa9 H = this.r.H(childAt);
            if (H != null) {
                H.b();
                childAt.getTop();
                m42Var.a = this.P;
                m42Var.b = this.b.U2.getTitle();
                U();
                this.w.f.add(m42Var);
                if (!R(file)) {
                    this.w.f.remove(m42Var);
                    return;
                } else {
                    V(1);
                    this.b.U2.setTitle(o42Var.b);
                    return;
                }
            }
            return;
        }
        int i4 = o42Var.a;
        if (i4 == R.drawable.files_gallery) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            e eVar = this.b.Z1;
            zv1 zv1Var = eVar instanceof zv1 ? (zv1) eVar : null;
            eq eqVar = new eq((byte) 4);
            eqVar.q(rv4.n != null ? rv4.n.d : null, new d32((byte) 5));
            sb8 sb8Var = new sb8(0, (bq6) eqVar.f, hashMap, arrayList, 0, zv1Var != null, zv1Var, false);
            sb8Var.m0 = true;
            sb8Var.t0 = new oz6(this, hashMap, arrayList);
            sb8Var.k0(this.W, false);
            e eVar2 = this.b.Z1;
            if (eVar2 != null) {
                eVar2.presentFragment(sb8Var);
            } else {
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(sb8Var);
                }
            }
            this.b.a(true);
            return;
        }
        if (i4 == R.drawable.files_music) {
            l42 l42Var = this.R;
            if (l42Var != null) {
                l42Var.S();
                return;
            }
            return;
        }
        int topForScroll = getTopForScroll();
        U();
        m42 m42Var2 = (m42) te4.l(1, this.w.f);
        this.b.U2.setTitle(m42Var2.b);
        File file2 = m42Var2.a;
        if (file2 != null) {
            R(file2);
        } else {
            S();
        }
        a0();
        this.F.g1(0, topForScroll);
        V(2);
    }

    public final boolean R(File file) {
        File file2;
        n42 n42Var;
        this.O = false;
        boolean canRead = file.canRead();
        j42 j42Var = this.r;
        String str = null;
        n42 n42Var2 = this.w;
        if (!canRead) {
            if ((!file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) && !file.getAbsolutePath().startsWith("/sdcard") && !file.getAbsolutePath().startsWith("/mnt/sdcard")) || Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro")) {
                W(nd6.M0(2131754706, null));
                return false;
            }
            this.P = file;
            n42Var2.e.clear();
            Environment.getExternalStorageState();
            hm.y(j42Var);
            this.V = true;
            n42Var2.f();
            return true;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                W(nd6.M0(2131743502, null));
                return false;
            }
            this.P = file;
            ArrayList arrayList = n42Var2.e;
            ArrayList arrayList2 = n42Var2.f;
            ArrayList arrayList3 = n42Var2.e;
            arrayList.clear();
            File j = ad4.j(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(j)) {
                    n42Var = n42Var2;
                } else {
                    o42 o42Var = new o42();
                    o42Var.b = file3.getName();
                    o42Var.f = file3;
                    if (file3.isDirectory()) {
                        o42Var.a = R.drawable.files_folder;
                        o42Var.c = nd6.M0(2131750613, str);
                        n42Var = n42Var2;
                    } else {
                        this.O = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        o42Var.d = split.length > 1 ? split[split.length - 1] : "?";
                        n42Var = n42Var2;
                        o42Var.c = hm.i0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            o42Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(o42Var);
                }
                i++;
                n42Var2 = n42Var;
                str = null;
            }
            n42 n42Var3 = n42Var2;
            o42 o42Var2 = new o42();
            o42Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((m42) b10.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    o42Var2.c = nd6.M0(2131750613, null);
                } else {
                    o42Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                o42Var2.c = nd6.M0(2131750613, null);
            }
            o42Var2.a = R.drawable.files_folder;
            o42Var2.f = file2;
            arrayList3.add(0, o42Var2);
            if (this.P != null) {
                Collections.sort(n42Var3.e, new f42(this, (byte) 0));
            }
            a0();
            hm.y(j42Var);
            this.V = true;
            int topForScroll = getTopForScroll();
            n42Var3.f();
            this.F.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            W(e.getLocalizedMessage());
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
    public final void S() {
        BufferedReader bufferedReader;
        o22 o22Var;
        int lastIndexOf;
        BufferedReader bufferedReader2 = null;
        this.P = null;
        this.O = false;
        this.w.e.clear();
        HashSet hashSet = new HashSet();
        if (Build.VERSION.SDK_INT >= 30) {
            Environment.isExternalStorageManager();
        }
        String path = Environment.getExternalStorageDirectory().getPath();
        String externalStorageState = Environment.getExternalStorageState();
        if (externalStorageState.equals("mounted") || externalStorageState.equals("mounted_ro")) {
            o42 o42Var = new o42();
            if (Environment.isExternalStorageRemovable()) {
                o42Var.b = nd6.M0(2131745536, null);
                o42Var.a = R.drawable.files_internal;
                o42Var.c = nd6.M0(2131750789, null);
            } else {
                o42Var.b = nd6.M0(2131748910, null);
                o42Var.a = R.drawable.files_storage;
                o42Var.c = nd6.M0(2131748912, null);
            }
            o42Var.f = Environment.getExternalStorageDirectory();
            this.w.e.add(o42Var);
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
                            if (f21.a) {
                                fd4.b(readLine);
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
                                    o42 o42Var2 = new o42();
                                    if (nextToken.toLowerCase().contains("sd")) {
                                        o42Var2.b = nd6.M0(2131745536, null);
                                    } else {
                                        o42Var2.b = nd6.M0(2131750788, null);
                                    }
                                    o42Var2.c = nd6.M0(2131750789, null);
                                    o42Var2.a = R.drawable.files_internal;
                                    o42Var2.f = new File(nextToken);
                                    this.w.e.add(o42Var2);
                                } catch (Exception e2) {
                                    fd4.g(e2, true);
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    fd4.g(e, true);
                }
                try {
                    break;
                } catch (Exception e4) {
                    fd4.g(e4, true);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e5) {
                        fd4.g(e5, true);
                    }
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            File file = new File(a.b.getExternalFilesDir(null), "Telegram");
            if (file.exists()) {
                o42 o42Var3 = new o42();
                o42Var3.b = "Telegram";
                o42Var3.c = nd6.M0(2131754202, null);
                o42Var3.a = R.drawable.files_folder;
                o42Var3.f = file;
                this.w.e.add(o42Var3);
            }
        } catch (Exception e6) {
            fd4.g(e6, true);
        }
        if (!this.e0 && ((o22Var = this.b) == null || !o22Var.B1)) {
            o42 o42Var4 = new o42();
            o42Var4.b = nd6.M0(2131750413, null);
            o42Var4.c = nd6.M0(2131750406, null);
            o42Var4.a = R.drawable.files_gallery;
            o42Var4.f = null;
            this.w.e.add(o42Var4);
        }
        if (this.b0) {
            o42 o42Var5 = new o42();
            o42Var5.b = nd6.M0(2131753913, null);
            o42Var5.c = nd6.M0(2131748037, null);
            o42Var5.a = R.drawable.files_music;
            o42Var5.f = null;
            this.w.e.add(o42Var5);
        }
        if (!((ArrayList) this.w.h).isEmpty()) {
            this.O = true;
        }
        hm.y(this.r);
        this.V = true;
        this.w.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean T(View view, Object obj) {
        boolean z;
        boolean z2 = obj instanceof o42;
        ArrayList arrayList = this.T;
        o22 o22Var = this.b;
        HashMap hashMap = this.S;
        HashMap hashMap2 = this.U;
        boolean z3 = false;
        if (!z2) {
            if (obj instanceof s67) {
                s67 s67Var = (s67) obj;
                wh4 wh4Var = new wh4(s67Var.e1(), s67.B0(s67Var.k));
                if (hashMap2.containsKey(wh4Var)) {
                    hashMap2.remove(wh4Var);
                } else if (hashMap2.size() < 100) {
                    hashMap2.put(wh4Var, s67Var);
                    z3 = true;
                }
                z = z3;
                if (o22Var.B1) {
                }
            }
            return false;
        }
        o42 o42Var = (o42) obj;
        File file = o42Var.f;
        if (file != null && !file.isDirectory()) {
            String absolutePath = o42Var.f.getAbsolutePath();
            if (hashMap.containsKey(absolutePath)) {
                hashMap.remove(absolutePath);
                arrayList.remove(absolutePath);
                z = false;
            } else {
                if (!o42Var.f.canRead()) {
                    W(nd6.M0(2131754706, null));
                    return false;
                }
                if (this.a0 && o42Var.e == null) {
                    W(nd6.a0("PassportUploadNotImage", null, 2131747145, new Object[0]));
                    return false;
                }
                if ((o42Var.f.length() > 2097152000 && !aec.h(aec.t0).p()) || o42Var.f.length() > 4194304000L) {
                    j66 j66Var = new j66(6, aec.t0, null, o22Var.c.getContext(), o22Var.Z1);
                    j66Var.I2 = true;
                    j66Var.x1();
                    j66Var.show();
                    return false;
                }
                if (this.W >= 0) {
                    int size = hashMap.size();
                    int i = this.W;
                    if (size >= i) {
                        W(nd6.a0("PassportUploadMaxReached", null, 2131747146, nd6.G(i, "Files", new Object[0])));
                        return false;
                    }
                }
                if ((!this.e0 || P(o42Var.f)) && o42Var.f.length() != 0) {
                    boolean z4 = o22Var.Q2;
                    hashMap.put(absolutePath, o42Var);
                    arrayList.add(absolutePath);
                    z = true;
                }
            }
            this.V = false;
            if (o22Var.B1) {
                if (view instanceof tha) {
                    ((tha) view).b(z, true);
                }
                o22Var.G1(z ? 1 : 2);
                return true;
            }
            if ((!hashMap.isEmpty() || !hashMap2.isEmpty()) && this.R != null && !this.L) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = hashMap2.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((s67) hashMap2.get((wh4) it.next()));
                }
                this.R.k(new ArrayList(arrayList), null, null, arrayList2, false, 0, 0L, false, 0L);
            }
            return true;
        }
        return false;
    }

    public final void U() {
        View m;
        n42 n42Var = this.x;
        n42Var.f.clear();
        ArrayList arrayList = n42Var.f;
        n42 n42Var2 = this.w;
        arrayList.addAll(n42Var2.f);
        ArrayList arrayList2 = n42Var.e;
        arrayList2.clear();
        arrayList2.addAll(n42Var2.e);
        ArrayList arrayList3 = (ArrayList) n42Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) n42Var2.h);
        n42Var.f();
        j42 j42Var = this.s;
        j42Var.setVisibility(0);
        j42 j42Var2 = this.r;
        j42Var.setPadding(j42Var2.getPaddingLeft(), j42Var2.getPaddingTop(), j42Var2.getPaddingRight(), j42Var2.getPaddingBottom());
        r32 r32Var = this.F;
        int K0 = r32Var.K0();
        if (K0 < 0 || (m = r32Var.m(K0)) == null) {
            return;
        }
        this.y.g1(K0, m.getTop() - j42Var.getPaddingTop());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(final int i) {
        j42 j42Var;
        final float L;
        ValueAnimator ofFloat;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.n = i;
        int i2 = 0;
        while (true) {
            int childCount = getChildCount();
            j42Var = this.r;
            if (i2 >= childCount) {
                i2 = 0;
                break;
            } else if (getChildAt(i2) == j42Var) {
                break;
            } else {
                i2++;
            }
        }
        j42 j42Var2 = this.s;
        if (i == 1) {
            L = hm.L(150.0f);
            j42Var2.setAlpha(1.0f);
            j42Var2.setScaleX(1.0f);
            j42Var2.setScaleY(1.0f);
            j42Var2.setTranslationX(0.0f);
            removeView(j42Var2);
            addView(j42Var2, i2);
            j42Var2.setVisibility(0);
            j42Var.setTranslationX(L);
            j42Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.g0 = ofFloat;
        } else {
            L = hm.L(150.0f);
            j42Var.setAlpha(0.0f);
            j42Var.setScaleX(0.95f);
            j42Var.setScaleY(0.95f);
            j42Var2.setScaleX(1.0f);
            j42Var2.setScaleY(1.0f);
            j42Var2.setTranslationX(0.0f);
            j42Var2.setAlpha(1.0f);
            removeView(j42Var2);
            addView(j42Var2, i2 + 1);
            j42Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.g0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: g42
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                v42 v42Var = v42.this;
                j42 j42Var3 = v42Var.r;
                j42 j42Var4 = v42Var.s;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = L * floatValue;
                if (b == 1) {
                    j42Var3.setTranslationX(f);
                    j42Var3.setAlpha(1.0f - floatValue);
                    j42Var3.invalidate();
                    j42Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    j42Var4.setScaleX(f2);
                    j42Var4.setScaleY(f2);
                    return;
                }
                j42Var4.setTranslationX(f);
                j42Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                j42Var4.invalidate();
                j42Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                j42Var3.setScaleX(f3);
                j42Var3.setScaleY(f3);
                j42Var4.invalidate();
            }
        });
        this.g0.addListener(new c91((Object) this, (byte) 17));
        ValueAnimator valueAnimator2 = this.g0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.g0.setInterpolator(r53.f);
        this.g0.start();
    }

    public final void W(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
        String M0 = nd6.M0(R.string.AppName, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = str;
        b10.u(null, 2131747526, alertDialog$Builder, null);
    }

    public final void Y() {
        aa9 adapter = this.r.getAdapter();
        boolean z = true;
        u42 u42Var = this.E;
        if (adapter != u42Var ? this.w.b() != 1 : !(u42Var.s.isEmpty() && u42Var.Q.isEmpty())) {
            z = false;
        }
        this.M.setVisibility(z ? 0 : 8);
        Z();
    }

    public final void Z() {
        View childAt;
        i42 i42Var = this.M;
        if (i42Var.getVisibility() != 0 || (childAt = this.r.getChildAt(0)) == null) {
            return;
        }
        float translationY = i42Var.getTranslationY();
        this.N = (childAt.getTop() + (i42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        i42Var.setTranslationY(translationY);
    }

    public final void a0() {
        r7 r7Var = this.G;
        if (r7Var == null || r7Var.w()) {
            return;
        }
        r7Var.setVisibility((this.O || this.w.f.isEmpty()) ? 0 : 8);
    }

    @Override // g22
    public final void d() {
        r7 r7Var = this.G;
        if (r7Var != null) {
            try {
                if (r7Var.getSearchField() != null) {
                    r7Var.getSearchField().setCursorColor(brb.v0(brb.j5, this.a));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override // g22
    public int getButtonsHideOffset() {
        return hm.L(62.0f);
    }

    @Override // g22
    public int getCurrentItemTop() {
        j42 j42Var = this.r;
        if (j42Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = j42Var.getChildAt(0);
        e99 e99Var = (e99) j42Var.H(childAt);
        int y = ((((int) childAt.getY()) - hm.m) - hm.L(4.0f)) - hm.L(8.0f);
        if (y > 0 && e99Var != null && e99Var.b() == 0) {
            i = y;
        }
        if (y < 0 || e99Var == null || e99Var.b() != 0) {
            y = i;
        }
        return hm.L(13.0f) + y;
    }

    @Override // g22
    public int getFirstOffset() {
        return hm.L(5.0f) + getListTopPadding();
    }

    @Override // g22
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override // g22
    public int getSelectedItemsCount() {
        return this.U.size() + this.S.size();
    }

    @Override // g22
    public ArrayList<csb> getThemeDescriptions() {
        ArrayList<csb> arrayList = new ArrayList<>();
        arrayList.add(new csb(this.G.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.j5));
        int i = brb.A5;
        j42 j42Var = this.r;
        arrayList.add(new csb(j42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(j42Var, 32, new Class[]{kfa.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.b7));
        arrayList.add(new csb(j42Var, 48, new Class[]{kfa.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.a7));
        arrayList.add(new csb(j42Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.i6));
        arrayList.add(new csb(j42Var, 0, new Class[]{View.class}, brb.j0, (Drawable[]) null, (bsb) null, brb.d7));
        arrayList.add(new csb(j42Var, 4, new Class[]{tha.class}, new String[]{"nameTextView"}, (Drawable[]) null, (bsb) null, brb.G6));
        arrayList.add(new csb(j42Var, 4, new Class[]{tha.class}, new String[]{"dateTextView"}, (Drawable[]) null, (bsb) null, brb.A6));
        arrayList.add(new csb(j42Var, TLObject.FLAG_13, new Class[]{tha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.i7));
        arrayList.add(new csb(j42Var, TLObject.FLAG_14, new Class[]{tha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.k7));
        arrayList.add(new csb(j42Var, 8, new Class[]{tha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bsb) null, brb.qj));
        arrayList.add(new csb(j42Var, 40, new Class[]{tha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bsb) null, brb.rj));
        arrayList.add(new csb(j42Var, 4, new Class[]{tha.class}, new String[]{"extTextView"}, (Drawable[]) null, (bsb) null, brb.sj));
        return arrayList;
    }

    @Override // g22
    public final int j() {
        return 1;
    }

    @Override // g22
    public final boolean k() {
        n42 n42Var = this.w;
        if (n42Var.f.size() <= 0) {
            return false;
        }
        U();
        m42 m42Var = (m42) te4.l(1, n42Var.f);
        this.b.U2.setTitle(m42Var.b);
        int topForScroll = getTopForScroll();
        File file = m42Var.a;
        if (file != null) {
            R(file);
        } else {
            S();
        }
        a0();
        this.F.g1(0, topForScroll);
        V(2);
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Z();
    }

    @Override // g22
    public final void p() {
        try {
            if (this.Q) {
                a.b.unregisterReceiver(this.f0);
                this.Q = false;
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        this.b.U2.p(true);
        r6 u = this.b.U2.u();
        u.removeView(this.H);
        u.removeView(this.G);
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.a0 = z;
    }

    public void setDelegate(l42 l42Var) {
        this.R = l42Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.W = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    @Override // g22
    public final void u() {
        this.H.setVisibility(8);
        this.G.setVisibility(8);
    }

    @Override // g22
    public final void w(int i) {
        if (i == 6) {
            rha.I0 = !rha.I0;
            SharedPreferences.Editor edit = ye7.f1().edit();
            edit.putBoolean("sortFilesByName", rha.I0);
            edit.apply();
            this.d0 = rha.I0;
            n42 n42Var = this.w;
            Collections.sort((ArrayList) n42Var.h, new f42(this, (byte) 1));
            if (this.P != null) {
                Collections.sort(n42Var.e, new f42(this, (byte) 0));
            }
            n42Var.f();
            this.H.setIcon(this.d0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        }
    }
}
