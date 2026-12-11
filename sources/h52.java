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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h52 extends p22 {
    public byte J;
    public final v42 K;
    public final v42 L;
    public final z42 M;
    public final z42 N;
    public final dh4 O;
    public final g52 P;
    public final d42 Q;
    public final xta R;
    public final xta S;
    public final dl4 T;
    public AnimatorSet U;
    public final ao4 V;
    public boolean W;
    public final u42 a0;
    public float b0;
    public boolean c0;
    public File d0;
    public boolean e0;
    public x42 f0;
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
    public final tk s0;
    public ValueAnimator t0;
    public boolean u0;

    public h52(int i, b32 b32Var, ewb ewbVar, Context context) {
        super(b32Var, ewbVar, context);
        Cursor cursor;
        final byte b = 0;
        this.e0 = false;
        this.g0 = new HashMap();
        this.h0 = new ArrayList();
        this.i0 = new HashMap();
        this.k0 = -1;
        this.o0 = -1;
        byte b2 = 3;
        this.s0 = new tk(this, b2);
        z42 z42Var = new z42(this, context);
        this.M = z42Var;
        final byte b3 = 1;
        this.m0 = i == 1;
        byte b4 = 2;
        boolean z = i == 2;
        this.r0 = z;
        this.q0 = uma.H0;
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
                            if (j <= li7.s1(djc.t0).n4.c1.f() * 1000) {
                                try {
                                    if (j2 <= li7.s1(djc.t0).n4.b1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        a52 a52Var = new a52();
                                        a52Var.b = file.getName();
                                        a52Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        a52Var.d = split.length > 1 ? split[split.length - 1] : "?";
                                        a52Var.c = am.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            a52Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.M.h).add(a52Var);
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
                    lf4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) z42Var.h, new r42(this, (byte) 1));
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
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
        wta D = this.d.h2.D();
        xta a = D.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, b4);
        this.R = a;
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        a.setContentDescription(jh6.M0(2131745492, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = jwb.j5;
        hxb.X(searchField, i2, ewbVar);
        hxb.v(searchField, i2, ewbVar);
        hxb.D(searchField, jwb.Me, ewbVar);
        xta a2 = D.a(6, this.q0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        this.S = a2;
        a2.setContentDescription(jh6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        ao4 ao4Var = new ao4(context, ewbVar);
        this.V = ao4Var;
        addView(ao4Var);
        u42 u42Var = new u42(this, context, ao4Var, ewbVar);
        this.a0 = u42Var;
        addView(u42Var, b1f.c(-1.0f, -1));
        u42Var.setVisibility(8);
        u42Var.setOnTouchListener(new ihc((byte) 1));
        v42 v42Var = new v42(this, context, ewbVar, (byte) 0);
        this.L = v42Var;
        v42Var.setSectionsType(2);
        v42Var.setVerticalScrollBarEnabled(false);
        dh4 dh4Var = new dh4(am.M(56.0f), 0, v42Var);
        this.O = dh4Var;
        v42Var.setLayoutManager(dh4Var);
        v42Var.setClipToPadding(false);
        z42 z42Var2 = new z42(this, context);
        this.N = z42Var2;
        v42Var.setAdapter(z42Var2);
        addView(v42Var, b1f.c(-1.0f, -1));
        v42Var.setVisibility(8);
        v42 v42Var2 = new v42(this, context, ewbVar, (byte) 1);
        this.K = v42Var2;
        v42Var2.y1();
        setBlur3Capture(v42Var2);
        this.r = true;
        this.n = true;
        v42Var2.setSectionsType(2);
        v42Var2.setVerticalScrollBarEnabled(false);
        d42 d42Var = new d42(this, am.M(56.0f) + this.d.T.c, v42Var2, b3);
        this.Q = d42Var;
        v42Var2.setLayoutManager(d42Var);
        v42Var2.setClipToPadding(false);
        v42Var2.setAdapter(this.M);
        addView(v42Var2, b1f.c(-1.0f, -1));
        this.P = new g52(this, context);
        v42Var2.setOnScrollListener(new y(this, (byte) 20));
        v42Var2.setOnItemClickListener(new me9(this) { // from class: q42
            public final /* synthetic */ h52 b;

            {
                this.b = this;
            }

            @Override // me9
            public final void d(int i3, View view) {
                byte b5 = b;
                h52 h52Var = this.b;
                switch (b5) {
                    case 0:
                        h52Var.e0(i3, view);
                        break;
                    default:
                        dl4 dl4Var = h52Var.T;
                        dl4Var.N0(true);
                        g52 g52Var = h52Var.P;
                        ArrayList arrayList = dl4Var.g3;
                        bl4 bl4Var = arrayList.isEmpty() ? dl4.l3[i3] : (bl4) arrayList.get(i3);
                        b32 b32Var2 = g52Var.Y.d;
                        ArrayList arrayList2 = g52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (bl4Var.b((bl4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(bl4Var);
                        b32Var2.h2.setSearchFilter(bl4Var);
                        b32Var2.h2.setSearchFieldText("");
                        g52Var.a0(null, null, true);
                        break;
                }
            }
        });
        v42Var2.setOnItemLongClickListener(new bf1((Object) this, (byte) 16));
        dl4 dl4Var = new dl4(context, ewbVar);
        this.T = dl4Var;
        dl4Var.setOnItemClickListener(new me9(this) { // from class: q42
            public final /* synthetic */ h52 b;

            {
                this.b = this;
            }

            @Override // me9
            public final void d(int i3, View view) {
                byte b5 = b3;
                h52 h52Var = this.b;
                switch (b5) {
                    case 0:
                        h52Var.e0(i3, view);
                        break;
                    default:
                        dl4 dl4Var2 = h52Var.T;
                        dl4Var2.N0(true);
                        g52 g52Var = h52Var.P;
                        ArrayList arrayList = dl4Var2.g3;
                        bl4 bl4Var = arrayList.isEmpty() ? dl4.l3[i3] : (bl4) arrayList.get(i3);
                        b32 b32Var2 = g52Var.Y.d;
                        ArrayList arrayList2 = g52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (bl4Var.b((bl4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(bl4Var);
                        b32Var2.h2.setSearchFilter(bl4Var);
                        b32Var2.h2.setSearchFieldText("");
                        g52Var.a0(null, null, true);
                        break;
                }
            }
        });
        hxb.h(jwb.h5, ewbVar, dl4Var);
        addView(dl4Var, b1f.e(-1, 44, 48));
        dl4Var.setTranslationY(-am.M(44.0f));
        dl4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        v42 v42Var = this.K;
        View childAt = v42Var.getChildAt(0);
        zf9 H = v42Var.H(childAt);
        int i = -v42Var.getPaddingTop();
        return (H == null || H.b() != 0) ? i : childAt.getTop() + i;
    }

    @Override // p22
    public final void A(boolean z) {
        this.u0 = z;
        this.S.setVisibility(z ? 0 : 8);
        if (z) {
            n0();
        } else {
            this.R.setVisibility(8);
        }
    }

    @Override // p22
    public final void J(int i) {
        if (i == 6) {
            uma.H0 = !uma.H0;
            SharedPreferences.Editor edit = li7.e1().edit();
            edit.putBoolean("sortFilesByName", uma.H0);
            edit.apply();
            this.q0 = uma.H0;
            z42 z42Var = this.M;
            Collections.sort((ArrayList) z42Var.h, new r42(this, (byte) 1));
            if (this.d0 != null) {
                Collections.sort(z42Var.e, new r42(this, (byte) 0));
            }
            z42Var.f();
            this.S.setIcon(this.q0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        }
    }

    @Override // p22
    public final void N(int i, int i2) {
        int M;
        b32 b32Var = this.d;
        qta qtaVar = b32Var.h2;
        k22 k22Var = b32Var.y2;
        boolean z = qtaVar.N || k22Var.J() > am.M(20.0f);
        b32Var.J = !z;
        if (z || k22Var.J() > am.M(20.0f)) {
            M = am.M(56.0f);
        } else {
            M = (b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - am.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        }
        this.K.x1(0, M + b32Var.T.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.T.getLayoutParams()).topMargin = b32Var.N0() + b32Var.T.c;
    }

    @Override // p22
    public final void O() {
        z42 z42Var = this.M;
        if (z42Var != null) {
            z42Var.f();
        }
        g52 g52Var = this.P;
        if (g52Var != null) {
            g52Var.f();
        }
    }

    @Override // p22
    public final void T(p22 p22Var) {
        this.g0.clear();
        this.i0.clear();
        this.P.S.clear();
        this.h0.clear();
        this.M.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(jh6.M0(2131745307, null));
        this.Q.g1(0, 0);
    }

    @Override // p22
    public final void V() {
        this.K.C0(0);
    }

    @Override // p22
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.g0.size();
        HashMap hashMap = this.i0;
        if ((size == 0 && hashMap.size() == 0) || this.f0 == null || this.W) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((ca7) hashMap.get((ck4) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList(this.h0);
        b32 b32Var = this.d;
        CharSequence[] charSequenceArr = {b32Var.j0().getText()};
        final ArrayList Y = rx6.d0(b32Var.N2).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return ck.Y(b32Var.N2, b32Var.k0(), b32Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new xkc() { // from class: p42
            @Override // xkc
            public final void a(Object obj) {
                h52 h52Var = h52.this;
                h52Var.W = true;
                h52Var.f0.l(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                h52Var.d.W(true);
            }
        }, 0L);
    }

    @Override // p22
    public final boolean Z() {
        return false;
    }

    public final void c0(File file) {
        File[] listFiles = file.listFiles();
        File k = gf4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    a52 a52Var = new a52();
                    a52Var.b = file2.getName();
                    a52Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    a52Var.d = split.length > 1 ? split[split.length - 1] : "?";
                    a52Var.c = am.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        a52Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.M.h).add(a52Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(gf4.E(file));
        if (file.length() == 0 || mimeTypeFromExtension == null || !ku9.i.contains(mimeTypeFromExtension)) {
            new m41(this.d.b, null).u(jh6.a0("InvalidFormatError", null, 2131748911, new Object[0]), jh6.M0(2131751062, null), null).j();
            return false;
        }
        if (file.length() > li7.s1(djc.t0).n4.b1.f()) {
            new m41(this.d.b, null).u(jh6.a0("TooLargeError", null, 2131743615, new Object[0]), jh6.a0("ErrorRingtoneSizeTooBig", null, 2131751061, Integer.valueOf(li7.s1(djc.t0).n4.b1.f() / 1024)), null).j();
            return false;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception unused) {
            i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i <= li7.s1(djc.t0).n4.c1.f() * 1000) {
            return true;
        }
        new m41(this.d.b, null).u(jh6.a0("TooLongError", null, 2131743614, new Object[0]), jh6.a0("ErrorRingtoneDurationTooLong", null, 2131751063, Integer.valueOf(li7.s1(djc.t0).n4.c1.f())), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        int i2;
        df9 adapter = this.K.getAdapter();
        z42 z42Var = this.M;
        if (adapter == z42Var) {
            O = z42Var.E(i);
        } else {
            g52 g52Var = this.P;
            O = g52Var.O(g52Var.S(i), g52Var.Q(i));
        }
        if (!(O instanceof a52)) {
            h0(view, O);
            return;
        }
        a52 a52Var = (a52) O;
        File file = a52Var.f;
        boolean isExternalStorageManager = Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : false;
        if (!o21.b && (((i2 = a52Var.a) == R.drawable.files_storage || i2 == R.drawable.files_internal) && !isExternalStorageManager)) {
            b32 b32Var = this.d;
            k22 k22Var = b32Var.y2;
            ewb ewbVar = b32Var.a;
            int i3 = b32Var.N2;
            if (b32Var.L2 == null || b32Var.L0 - b32Var.M0 >= 0) {
                this.f0.A();
                return;
            } else if (li7.s1(i3).N3() || li7.s1(i3).n4.r1.f() <= b32Var.M0) {
                gwb.x(null, 2131743614, new m41(k22Var, ewbVar), ewbVar);
                return;
            } else {
                new m41(k22Var, ewbVar).f(li7.s1(i3).n4.r1.f(), new es0(b32Var, (byte) 8)).j();
                return;
            }
        }
        if (file != null) {
            if (!file.isDirectory()) {
                h0(view, a52Var);
                return;
            }
            y42 y42Var = new y42();
            View childAt = this.K.getChildAt(0);
            zf9 H = this.K.H(childAt);
            if (H != null) {
                H.b();
                childAt.getTop();
                y42Var.a = this.d0;
                y42Var.b = getHeaderTitle() != null ? getHeaderTitle().toString() : null;
                i0();
                this.M.f.add(y42Var);
                if (!f0(file)) {
                    this.M.f.remove(y42Var);
                    return;
                } else {
                    j0(1);
                    setHeaderTitle(a52Var.b);
                    return;
                }
            }
            return;
        }
        int i4 = a52Var.a;
        if (i4 == R.drawable.files_gallery) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            e eVar = this.d.k1;
            hw1 hw1Var = eVar instanceof hw1 ? (hw1) eVar : null;
            dq dqVar = new dq((byte) 4);
            dqVar.q(zx4.n != null ? zx4.n.d : null, new p32((byte) 5));
            vg8 vg8Var = new vg8(0, (lt6) dqVar.f, hashMap, arrayList, 0, hw1Var != null, hw1Var, false);
            vg8Var.m0 = true;
            vg8Var.t0 = new x27(this, hashMap, arrayList);
            vg8Var.l0(this.k0, false);
            e eVar2 = this.d.k1;
            if (eVar2 != null) {
                eVar2.presentFragment(vg8Var);
            } else {
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(vg8Var);
                }
            }
            this.d.W(true);
            return;
        }
        if (i4 == R.drawable.files_music) {
            x42 x42Var = this.f0;
            if (x42Var != null) {
                x42Var.T();
                return;
            }
            return;
        }
        int topForScroll = getTopForScroll();
        i0();
        y42 y42Var2 = (y42) ah4.l(1, this.M.f);
        setHeaderTitle(y42Var2.b);
        File file2 = y42Var2.a;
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
        z42 z42Var;
        this.c0 = false;
        boolean canRead = file.canRead();
        v42 v42Var = this.K;
        String str = null;
        z42 z42Var2 = this.M;
        if (!canRead) {
            if ((!file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) && !file.getAbsolutePath().startsWith("/sdcard") && !file.getAbsolutePath().startsWith("/mnt/sdcard")) || Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro")) {
                k0(jh6.M0(2131754706, null));
                return false;
            }
            this.d0 = file;
            z42Var2.e.clear();
            Environment.getExternalStorageState();
            am.y(v42Var);
            this.j0 = true;
            z42Var2.f();
            return true;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(jh6.M0(2131743453, null));
                return false;
            }
            this.d0 = file;
            ArrayList arrayList = z42Var2.e;
            ArrayList arrayList2 = z42Var2.f;
            ArrayList arrayList3 = z42Var2.e;
            arrayList.clear();
            File k = gf4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    z42Var = z42Var2;
                } else {
                    a52 a52Var = new a52();
                    a52Var.b = file3.getName();
                    a52Var.f = file3;
                    if (file3.isDirectory()) {
                        a52Var.a = R.drawable.files_folder;
                        a52Var.c = jh6.M0(2131750639, str);
                        z42Var = z42Var2;
                    } else {
                        this.c0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        a52Var.d = split.length > 1 ? split[split.length - 1] : "?";
                        z42Var = z42Var2;
                        a52Var.c = am.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            a52Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(a52Var);
                }
                i++;
                z42Var2 = z42Var;
                str = null;
            }
            z42 z42Var3 = z42Var2;
            a52 a52Var2 = new a52();
            a52Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((y42) j10.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    a52Var2.c = jh6.M0(2131750639, null);
                } else {
                    a52Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                a52Var2.c = jh6.M0(2131750639, null);
            }
            a52Var2.a = R.drawable.files_folder;
            a52Var2.f = file2;
            arrayList3.add(0, a52Var2);
            if (this.d0 != null) {
                Collections.sort(z42Var3.e, new r42(this, (byte) 0));
            }
            n0();
            am.y(v42Var);
            this.j0 = true;
            int topForScroll = getTopForScroll();
            z42Var3.f();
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
        b32 b32Var;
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
            a52 a52Var = new a52();
            if (Environment.isExternalStorageRemovable()) {
                a52Var.b = jh6.M0(2131745496, null);
                a52Var.a = R.drawable.files_internal;
                a52Var.c = jh6.M0(2131750815, null);
            } else {
                a52Var.b = jh6.M0(2131748918, null);
                a52Var.a = R.drawable.files_storage;
                a52Var.c = jh6.M0(2131748920, null);
            }
            a52Var.f = Environment.getExternalStorageDirectory();
            this.M.e.add(a52Var);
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
                            if (o21.a) {
                                lf4.b(readLine);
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
                                    a52 a52Var2 = new a52();
                                    if (nextToken.toLowerCase().contains("sd")) {
                                        a52Var2.b = jh6.M0(2131745496, null);
                                    } else {
                                        a52Var2.b = jh6.M0(2131750814, null);
                                    }
                                    a52Var2.c = jh6.M0(2131750815, null);
                                    a52Var2.a = R.drawable.files_internal;
                                    a52Var2.f = new File(nextToken);
                                    this.M.e.add(a52Var2);
                                } catch (Exception e2) {
                                    lf4.g(e2, true);
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    lf4.g(e, true);
                }
                try {
                    break;
                } catch (Exception e4) {
                    lf4.g(e4, true);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e5) {
                        lf4.g(e5, true);
                    }
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            File file = new File(a.b.getExternalFilesDir(null), "Telegram");
            if (file.exists()) {
                a52 a52Var3 = new a52();
                a52Var3.b = "Telegram";
                a52Var3.c = jh6.M0(2131754226, null);
                a52Var3.a = R.drawable.files_folder;
                a52Var3.f = file;
                this.M.e.add(a52Var3);
            }
        } catch (Exception e6) {
            lf4.g(e6, true);
        }
        if (!this.r0 && ((b32Var = this.d) == null || !b32Var.I0)) {
            a52 a52Var4 = new a52();
            a52Var4.b = jh6.M0(2131750439, null);
            a52Var4.c = jh6.M0(2131750432, null);
            a52Var4.a = R.drawable.files_gallery;
            a52Var4.f = null;
            this.M.e.add(a52Var4);
        }
        if (this.m0) {
            a52 a52Var5 = new a52();
            a52Var5.b = jh6.M0(2131753937, null);
            a52Var5.c = jh6.M0(2131748042, null);
            a52Var5.a = R.drawable.files_music;
            a52Var5.f = null;
            this.M.e.add(a52Var5);
        }
        if (!((ArrayList) this.M.h).isEmpty()) {
            this.c0 = true;
        }
        am.y(this.K);
        this.j0 = true;
        this.M.f();
    }

    @Override // p22
    public int getButtonsHideOffset() {
        return am.M(62.0f);
    }

    @Override // p22
    public int getCurrentItemTop() {
        v42 v42Var = this.K;
        if (v42Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = v42Var.getChildAt(0);
        ie9 ie9Var = (ie9) v42Var.H(childAt);
        int y = ((((int) childAt.getY()) - this.d.T.c) - am.M(4.0f)) - am.M(8.0f);
        if (y > 0 && ie9Var != null && ie9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || ie9Var == null || ie9Var.b() != 0) {
            y = i;
        }
        return am.M(13.0f) + y;
    }

    @Override // p22
    public int getFirstOffset() {
        return am.M(5.0f) + getListTopPadding();
    }

    @Override // p22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // p22
    public int getSelectedItemsCount() {
        return this.i0.size() + this.g0.size();
    }

    @Override // p22
    public ArrayList<jxb> getThemeDescriptions() {
        ArrayList<jxb> arrayList = new ArrayList<>();
        arrayList.add(new jxb(this.R.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.j5));
        int i = jwb.A5;
        v42 v42Var = this.K;
        arrayList.add(new jxb(v42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(v42Var, 32, new Class[]{mka.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.b7));
        arrayList.add(new jxb(v42Var, 48, new Class[]{mka.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.a7));
        arrayList.add(new jxb(v42Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.i6));
        arrayList.add(new jxb(v42Var, 0, new Class[]{View.class}, jwb.j0, (Drawable[]) null, (ixb) null, jwb.d7));
        arrayList.add(new jxb(v42Var, 4, new Class[]{wma.class}, new String[]{"nameTextView"}, (Drawable[]) null, (ixb) null, jwb.G6));
        arrayList.add(new jxb(v42Var, 4, new Class[]{wma.class}, new String[]{"dateTextView"}, (Drawable[]) null, (ixb) null, jwb.A6));
        arrayList.add(new jxb(v42Var, TLObject.FLAG_13, new Class[]{wma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.i7));
        arrayList.add(new jxb(v42Var, TLObject.FLAG_14, new Class[]{wma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.k7));
        arrayList.add(new jxb(v42Var, 8, new Class[]{wma.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (ixb) null, jwb.oj));
        arrayList.add(new jxb(v42Var, 40, new Class[]{wma.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (ixb) null, jwb.pj));
        arrayList.add(new jxb(v42Var, 4, new Class[]{wma.class}, new String[]{"extTextView"}, (Drawable[]) null, (ixb) null, jwb.qj));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h0(View view, Object obj) {
        boolean z;
        boolean z2 = obj instanceof a52;
        ArrayList arrayList = this.h0;
        b32 b32Var = this.d;
        HashMap hashMap = this.g0;
        HashMap hashMap2 = this.i0;
        boolean z3 = false;
        if (!z2) {
            if (obj instanceof ca7) {
                ca7 ca7Var = (ca7) obj;
                ck4 ck4Var = new ck4(ca7Var.f1(), ca7.B0(ca7Var.k));
                if (hashMap2.containsKey(ck4Var)) {
                    hashMap2.remove(ck4Var);
                } else if (hashMap2.size() < 100) {
                    hashMap2.put(ck4Var, ca7Var);
                    z3 = true;
                }
                z = z3;
                if (b32Var.I0) {
                }
            }
            return false;
        }
        a52 a52Var = (a52) obj;
        File file = a52Var.f;
        if (file != null && !file.isDirectory()) {
            String absolutePath = a52Var.f.getAbsolutePath();
            if (hashMap.containsKey(absolutePath)) {
                hashMap.remove(absolutePath);
                arrayList.remove(absolutePath);
                z = false;
            } else {
                if (!a52Var.f.canRead()) {
                    k0(jh6.M0(2131754706, null));
                    return false;
                }
                if (this.l0 && a52Var.e == null) {
                    k0(jh6.a0("PassportUploadNotImage", null, 2131747108, new Object[0]));
                    return false;
                }
                if ((a52Var.f.length() > 2097152000 && !djc.h(djc.t0).p()) || a52Var.f.length() > 4194304000L) {
                    da6 da6Var = new da6(6, djc.t0, null, b32Var.b.getContext(), b32Var.k1);
                    da6Var.E2 = true;
                    da6Var.r1();
                    da6Var.show();
                    return false;
                }
                if (this.k0 >= 0) {
                    int size = hashMap.size();
                    int i = this.k0;
                    if (size >= i) {
                        k0(jh6.a0("PassportUploadMaxReached", null, 2131747109, jh6.G(i, "Files", new Object[0])));
                        return false;
                    }
                }
                if ((!this.r0 || d0(a52Var.f)) && a52Var.f.length() != 0) {
                    boolean z4 = b32Var.c2;
                    hashMap.put(absolutePath, a52Var);
                    arrayList.add(absolutePath);
                    z = true;
                }
            }
            this.j0 = false;
            if (b32Var.I0) {
                if (view instanceof wma) {
                    ((wma) view).b(z, true);
                }
                b32Var.m1(z ? 1 : 2);
                return true;
            }
            if ((!hashMap.isEmpty() || !hashMap2.isEmpty()) && this.f0 != null && !this.W) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = hashMap2.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((ca7) hashMap2.get((ck4) it.next()));
                }
                this.f0.l(new ArrayList(arrayList), null, null, arrayList2, false, 0, 0L, false, 0L);
            }
            return true;
        }
        return false;
    }

    @Override // p22
    public final void i() {
        xta xtaVar = this.R;
        if (xtaVar != null) {
            try {
                if (xtaVar.getSearchField() != null) {
                    xtaVar.getSearchField().setCursorColor(jwb.w0(jwb.j5, this.c));
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        z42 z42Var = this.N;
        z42Var.f.clear();
        ArrayList arrayList = z42Var.f;
        z42 z42Var2 = this.M;
        arrayList.addAll(z42Var2.f);
        ArrayList arrayList2 = z42Var.e;
        arrayList2.clear();
        arrayList2.addAll(z42Var2.e);
        ArrayList arrayList3 = (ArrayList) z42Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) z42Var2.h);
        z42Var.f();
        v42 v42Var = this.L;
        v42Var.setVisibility(0);
        v42 v42Var2 = this.K;
        v42Var.setPadding(v42Var2.getPaddingLeft(), v42Var2.getPaddingTop(), v42Var2.getPaddingRight(), v42Var2.getPaddingBottom());
        d42 d42Var = this.Q;
        int K0 = d42Var.K0();
        if (K0 < 0 || (m = d42Var.m(K0)) == null) {
            return;
        }
        this.O.g1(K0, m.getTop() - v42Var.getPaddingTop());
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        v42 v42Var = this.L;
        int indexOfChild = indexOfChild(v42Var);
        v42 v42Var2 = this.K;
        if (indexOfChild < indexOfChild(v42Var2)) {
            arrayList.add(v42Var);
            arrayList.add(v42Var2);
        } else {
            arrayList.add(v42Var2);
            arrayList.add(v42Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(final int i) {
        v42 v42Var;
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
            v42Var = this.K;
            if (i2 >= childCount) {
                i2 = 0;
                break;
            } else if (getChildAt(i2) == v42Var) {
                break;
            } else {
                i2++;
            }
        }
        v42 v42Var2 = this.L;
        if (i == 1) {
            M = am.M(150.0f);
            v42Var2.setAlpha(1.0f);
            v42Var2.setScaleX(1.0f);
            v42Var2.setScaleY(1.0f);
            v42Var2.setTranslationX(0.0f);
            removeView(v42Var2);
            addView(v42Var2, i2);
            v42Var2.setVisibility(0);
            v42Var.setTranslationX(M);
            v42Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.t0 = ofFloat;
        } else {
            M = am.M(150.0f);
            v42Var.setAlpha(0.0f);
            v42Var.setScaleX(0.95f);
            v42Var.setScaleY(0.95f);
            v42Var2.setScaleX(1.0f);
            v42Var2.setScaleY(1.0f);
            v42Var2.setTranslationX(0.0f);
            v42Var2.setAlpha(1.0f);
            removeView(v42Var2);
            addView(v42Var2, i2 + 1);
            v42Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.t0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: s42
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                h52 h52Var = h52.this;
                v42 v42Var3 = h52Var.K;
                v42 v42Var4 = h52Var.L;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    v42Var3.setTranslationX(f);
                    v42Var3.setAlpha(1.0f - floatValue);
                    v42Var3.invalidate();
                    v42Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    v42Var4.setScaleX(f2);
                    v42Var4.setScaleY(f2);
                    return;
                }
                v42Var4.setTranslationX(f);
                v42Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                v42Var4.invalidate();
                v42Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                v42Var3.setScaleX(f3);
                v42Var3.setScaleY(f3);
                v42Var4.invalidate();
            }
        });
        this.t0.addListener(new l91((Object) this, (byte) 16));
        ValueAnimator valueAnimator2 = this.t0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.t0.setInterpolator(r63.f);
        this.t0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = jh6.M0(R.string.AppName, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = str;
        j10.u(null, 2131747489, alertDialog$Builder, null);
    }

    public final void l0() {
        df9 adapter = this.K.getAdapter();
        boolean z = true;
        g52 g52Var = this.P;
        if (adapter != g52Var ? this.M.b() != 1 : !(g52Var.s.isEmpty() && g52Var.Q.isEmpty())) {
            z = false;
        }
        this.a0.setVisibility(z ? 0 : 8);
        m0();
    }

    public final void m0() {
        View childAt;
        u42 u42Var = this.a0;
        if (u42Var.getVisibility() != 0 || (childAt = this.K.getChildAt(0)) == null) {
            return;
        }
        float translationY = u42Var.getTranslationY();
        this.b0 = (childAt.getTop() + (u42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        u42Var.setTranslationY(translationY);
    }

    public final void n0() {
        xta xtaVar = this.R;
        if (xtaVar == null || xtaVar.w()) {
            return;
        }
        xtaVar.setVisibility((this.u0 && (this.c0 || this.M.f.isEmpty())) ? 0 : 8);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    @Override // p22
    public final int r() {
        return 1;
    }

    @Override // p22
    public final boolean s() {
        z42 z42Var = this.M;
        if (z42Var.f.size() <= 0) {
            return false;
        }
        i0();
        y42 y42Var = (y42) ah4.l(1, z42Var.f);
        setHeaderTitle(y42Var.b);
        int topForScroll = getTopForScroll();
        File file = y42Var.a;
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

    public void setDelegate(x42 x42Var) {
        this.f0 = x42Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.k0 = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // p22
    public final void w() {
        try {
            if (this.e0) {
                a.b.unregisterReceiver(this.s0);
                this.e0 = false;
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        this.d.h2.x(true);
        wta D = this.d.h2.D();
        D.removeView(this.S);
        D.removeView(this.R);
    }
}
