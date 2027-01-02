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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l32 extends t02 {
    public byte M;
    public final z22 N;
    public final z22 O;
    public final d32 P;
    public final d32 Q;
    public final qe4 R;
    public final k32 S;
    public final h22 T;
    public final zja U;
    public final zja V;
    public final gi4 W;
    public AnimatorSet a0;
    public final fl4 b0;
    public boolean c0;
    public final y22 d0;
    public float e0;
    public boolean f0;
    public File g0;
    public boolean h0;
    public b32 i0;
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
    public final il v0;
    public ValueAnimator w0;
    public boolean x0;

    public l32(int i, f12 f12Var, ave aveVar, Context context) {
        super(f12Var, aveVar, context);
        final byte b = 0;
        this.h0 = false;
        this.j0 = new HashMap();
        this.k0 = new ArrayList();
        this.l0 = new HashMap();
        this.n0 = -1;
        this.r0 = -1;
        byte b2 = 3;
        this.v0 = new il(this, b2);
        d32 d32Var = new d32(this, context);
        this.P = d32Var;
        final byte b3 = 1;
        this.p0 = i == 1;
        int i2 = 2;
        boolean z = i == 2;
        this.u0 = z;
        this.t0 = yda.I0;
        int i3 = 4;
        try {
            if (z) {
                try {
                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "duration", "_size", "mime_type"}, "is_music != 0", null, "date_added DESC");
                    while (query.moveToNext()) {
                        try {
                            File file = new File(query.getString(1));
                            long j = query.getLong(i2);
                            long j2 = query.getLong(b2);
                            String string = query.getString(i3);
                            if (j <= rd7.w1(yhf.w0).r4.k1.f() * 1000 && j2 <= rd7.w1(yhf.w0).r4.j1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                e32 e32Var = new e32();
                                e32Var.b = file.getName();
                                e32Var.f = file;
                                String name = file.getName();
                                String[] split = name.split("\\.");
                                e32Var.d = split.length > 1 ? split[split.length - 1] : "?";
                                e32Var.c = pm.j0(file.length(), false, false);
                                String lowerCase = name.toLowerCase();
                                if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                    e32Var.e = file.getAbsolutePath();
                                }
                                ((ArrayList) this.P.h).add(e32Var);
                            }
                            b2 = 3;
                            i2 = 2;
                            i3 = 4;
                        } finally {
                        }
                    }
                    query.close();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) d32Var.h, new v22(this, (byte) 1));
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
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
        yja E = this.d.k2.E();
        zja a = E.a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new m30(this, (byte) 2);
        this.U = a;
        a.setSearchFieldHint(md6.M0(2131745365, null));
        a.setContentDescription(md6.M0(2131745365, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i4 = eve.d5;
        fwe.X(searchField, i4, aveVar);
        fwe.v(searchField, i4, aveVar);
        fwe.D(searchField, eve.Ge, aveVar);
        zja a2 = E.a(6, this.t0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        this.V = a2;
        a2.setContentDescription(md6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        fl4 fl4Var = new fl4(context, aveVar);
        this.b0 = fl4Var;
        addView(fl4Var);
        y22 y22Var = new y22(this, context, fl4Var, aveVar, (byte) 0);
        this.d0 = y22Var;
        addView(y22Var, f2i.c(-1.0f, -1));
        y22Var.setVisibility(8);
        y22Var.setOnTouchListener(new agf((byte) 1));
        z22 z22Var = new z22(this, context, aveVar, (byte) 0);
        this.O = z22Var;
        z22Var.setSectionsType(2);
        z22Var.setVerticalScrollBarEnabled(false);
        qe4 qe4Var = new qe4(pm.M(56.0f), 0, z22Var);
        this.R = qe4Var;
        z22Var.setLayoutManager(qe4Var);
        z22Var.setClipToPadding(false);
        d32 d32Var2 = new d32(this, context);
        this.Q = d32Var2;
        z22Var.setAdapter(d32Var2);
        addView(z22Var, f2i.c(-1.0f, -1));
        z22Var.setVisibility(8);
        z22 z22Var2 = new z22(this, context, aveVar, (byte) 1);
        this.N = z22Var2;
        z22Var2.z1();
        setBlur3Capture(z22Var2);
        this.r = true;
        this.n = true;
        z22Var2.setSectionsType(2);
        z22Var2.setVerticalScrollBarEnabled(false);
        h22 h22Var = new h22(this, pm.M(56.0f) + this.d.W.c, z22Var2, b3);
        this.T = h22Var;
        z22Var2.setLayoutManager(h22Var);
        z22Var2.setClipToPadding(false);
        z22Var2.setAdapter(this.P);
        addView(z22Var2, f2i.c(-1.0f, -1));
        this.S = new k32(this, context);
        z22Var2.setOnScrollListener(new x(this, (byte) 21));
        z22Var2.setOnItemClickListener(new o79(this) { // from class: u22
            public final /* synthetic */ l32 b;

            {
                this.b = this;
            }

            @Override // o79
            public final void f(int i5, View view) {
                byte b4 = b;
                l32 l32Var = this.b;
                switch (b4) {
                    case 0:
                        l32Var.e0(i5, view);
                        break;
                    default:
                        gi4 gi4Var = l32Var.W;
                        gi4Var.P0(true);
                        k32 k32Var = l32Var.S;
                        ArrayList arrayList = gi4Var.i3;
                        ei4 ei4Var = arrayList.isEmpty() ? gi4.n3[i5] : (ei4) arrayList.get(i5);
                        f12 f12Var2 = k32Var.b0.d;
                        ArrayList arrayList2 = k32Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (ei4Var.b((ei4) arrayList2.get(i6))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(ei4Var);
                        f12Var2.k2.setSearchFilter(ei4Var);
                        f12Var2.k2.setSearchFieldText("");
                        k32Var.a0(null, null, true);
                        break;
                }
            }
        });
        z22Var2.setOnItemLongClickListener(new rc1((Object) this, (byte) 17));
        gi4 gi4Var = new gi4(context, aveVar);
        this.W = gi4Var;
        gi4Var.setOnItemClickListener(new o79(this) { // from class: u22
            public final /* synthetic */ l32 b;

            {
                this.b = this;
            }

            @Override // o79
            public final void f(int i5, View view) {
                byte b4 = b3;
                l32 l32Var = this.b;
                switch (b4) {
                    case 0:
                        l32Var.e0(i5, view);
                        break;
                    default:
                        gi4 gi4Var2 = l32Var.W;
                        gi4Var2.P0(true);
                        k32 k32Var = l32Var.S;
                        ArrayList arrayList = gi4Var2.i3;
                        ei4 ei4Var = arrayList.isEmpty() ? gi4.n3[i5] : (ei4) arrayList.get(i5);
                        f12 f12Var2 = k32Var.b0.d;
                        ArrayList arrayList2 = k32Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (ei4Var.b((ei4) arrayList2.get(i6))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(ei4Var);
                        f12Var2.k2.setSearchFilter(ei4Var);
                        f12Var2.k2.setSearchFieldText("");
                        k32Var.a0(null, null, true);
                        break;
                }
            }
        });
        fwe.h(eve.b5, aveVar, gi4Var);
        addView(gi4Var, f2i.e(-1, 44, 48));
        gi4Var.setTranslationY(-pm.M(44.0f));
        gi4Var.setVisibility(4);
        h0();
        o0();
        m0();
    }

    private int getTopForScroll() {
        z22 z22Var = this.N;
        View childAt = z22Var.getChildAt(0);
        z89 J = z22Var.J(childAt);
        int i = -z22Var.getPaddingTop();
        return (J == null || J.b() != 0) ? i : childAt.getTop() + i;
    }

    @Override // t02
    public final void A(boolean z) {
        this.x0 = z;
        this.V.setVisibility(z ? 0 : 8);
        if (z) {
            o0();
        } else {
            this.U.setVisibility(8);
        }
    }

    @Override // t02
    public final void I(int i) {
        if (i == 6) {
            yda.I0 = !yda.I0;
            SharedPreferences.Editor edit = rd7.g1().edit();
            edit.putBoolean("sortFilesByName", yda.I0);
            edit.apply();
            this.t0 = yda.I0;
            d32 d32Var = this.P;
            Collections.sort((ArrayList) d32Var.h, new v22(this, (byte) 1));
            if (this.g0 != null) {
                Collections.sort(d32Var.e, new v22(this, (byte) 0));
            }
            d32Var.f();
            this.V.setIcon(this.t0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        }
    }

    @Override // t02
    public final void M(int i, int i2) {
        int M;
        f12 f12Var = this.d;
        sja sjaVar = f12Var.k2;
        p02 p02Var = f12Var.B2;
        boolean z = sjaVar.Q || p02Var.J() > pm.M(20.0f);
        f12Var.M = !z;
        if (z || p02Var.J() > pm.M(20.0f)) {
            M = pm.M(56.0f);
        } else {
            M = (f12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pm.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        }
        this.N.y1(0, M + f12Var.W.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.W.getLayoutParams()).topMargin = f12Var.N0() + f12Var.W.c;
    }

    @Override // t02
    public final void N() {
        d32 d32Var = this.P;
        if (d32Var != null) {
            d32Var.f();
        }
        k32 k32Var = this.S;
        if (k32Var != null) {
            k32Var.f();
        }
    }

    @Override // t02
    public final void T(t02 t02Var) {
        this.j0.clear();
        this.l0.clear();
        this.S.V.clear();
        this.k0.clear();
        this.P.f.clear();
        h0();
        o0();
        m0();
        setHeaderTitle(md6.M0(2131745180, null));
        this.T.g1(0, 0);
    }

    @Override // t02
    public final void V() {
        this.N.E0(0);
    }

    @Override // t02
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.j0.size();
        HashMap hashMap = this.l0;
        if ((size == 0 && hashMap.size() == 0) || this.i0 == null || this.c0) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((n57) hashMap.get((jh4) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList(this.k0);
        f12 f12Var = this.d;
        CharSequence[] charSequenceArr = {f12Var.j0().getText()};
        final ArrayList Z = ut6.e0(f12Var.Q2).Z(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return sk.Y(f12Var.Q2, f12Var.k0(), f12Var.e0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new xjf() { // from class: t22
            @Override // xjf
            public final void a(Object obj) {
                l32 l32Var = l32.this;
                l32Var.c0 = true;
                l32Var.i0.h(arrayList2, charSequence, Z, arrayList, z, i, j, z2, ((Long) obj).longValue());
                l32Var.d.V(true);
            }
        }, 0L);
    }

    @Override // t02
    public final boolean Z() {
        return false;
    }

    public final void c0(File file) {
        File[] listFiles = file.listFiles();
        File k = sc4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    e32 e32Var = new e32();
                    e32Var.b = file2.getName();
                    e32Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    e32Var.d = split.length > 1 ? split[split.length - 1] : "?";
                    e32Var.c = pm.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        e32Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.P.h).add(e32Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(sc4.F(file));
        if (file.length() == 0 || mimeTypeFromExtension == null || !im9.i.contains(mimeTypeFromExtension)) {
            new d41(this.d.b, null).u(md6.a0("InvalidFormatError", null, 2131748823, new Object[0]), md6.M0(2131751026, null), null).j();
            return false;
        }
        if (file.length() > rd7.w1(yhf.w0).r4.j1.f()) {
            new d41(this.d.b, null).u(md6.a0("TooLargeError", null, 2131743392, new Object[0]), md6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(rd7.w1(yhf.w0).r4.j1.f() / 1024)), null).j();
            return false;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception unused) {
            i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i <= rd7.w1(yhf.w0).r4.k1.f() * 1000) {
            return true;
        }
        new d41(this.d.b, null).u(md6.a0("TooLongError", null, 2131743391, new Object[0]), md6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(rd7.w1(yhf.w0).r4.k1.f())), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        int i2;
        d89 adapter = this.N.getAdapter();
        d32 d32Var = this.P;
        if (adapter == d32Var) {
            O = d32Var.E(i);
        } else {
            k32 k32Var = this.S;
            O = k32Var.O(k32Var.S(i), k32Var.Q(i));
        }
        if (!(O instanceof e32)) {
            i0(view, O);
            return;
        }
        e32 e32Var = (e32) O;
        File file = e32Var.f;
        boolean isExternalStorageManager = Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : false;
        byte b = 8;
        if (!i21.b && (((i2 = e32Var.a) == R.drawable.files_storage || i2 == R.drawable.files_internal) && !isExternalStorageManager)) {
            f12 f12Var = this.d;
            p02 p02Var = f12Var.B2;
            ave aveVar = f12Var.a;
            int i3 = f12Var.Q2;
            if (f12Var.O2 == null || f12Var.O0 - f12Var.P0 >= 0) {
                this.i0.D();
                return;
            } else if (rd7.w1(i3).R3() || rd7.w1(i3).r4.z1.f() <= f12Var.P0) {
                dja.u(null, 2131743391, new d41(p02Var, aveVar), aveVar);
                return;
            } else {
                new d41(p02Var, aveVar).f(rd7.w1(i3).r4.z1.f(), new fs0(f12Var, b)).j();
                return;
            }
        }
        if (file != null) {
            if (!file.isDirectory()) {
                i0(view, e32Var);
                return;
            }
            c32 c32Var = new c32();
            View childAt = this.N.getChildAt(0);
            z89 J = this.N.J(childAt);
            if (J != null) {
                J.b();
                childAt.getTop();
                c32Var.a = this.g0;
                c32Var.b = getHeaderTitle() != null ? getHeaderTitle().toString() : null;
                j0();
                this.P.f.add(c32Var);
                if (!g0(file)) {
                    this.P.f.remove(c32Var);
                    return;
                } else {
                    k0(1);
                    setHeaderTitle(e32Var.b);
                    return;
                }
            }
            return;
        }
        int i4 = e32Var.a;
        if (i4 == R.drawable.files_gallery) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            e eVar = this.d.n1;
            ku1 ku1Var = eVar instanceof ku1 ? (ku1) eVar : null;
            sq sqVar = new sq((byte) 6);
            sqVar.t(iv4.n != null ? iv4.n.d : null, new nw1(b));
            wb8 wb8Var = new wb8(0, (mp6) sqVar.f, hashMap, arrayList, 0, ku1Var != null, ku1Var, false);
            wb8Var.p0 = true;
            wb8Var.w0 = new yy6(this, hashMap, arrayList);
            wb8Var.s0(this.n0, false);
            e eVar2 = this.d.n1;
            if (eVar2 != null) {
                eVar2.presentFragment(wb8Var);
            } else {
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(wb8Var);
                }
            }
            this.d.V(true);
            return;
        }
        if (i4 == R.drawable.files_music) {
            b32 b32Var = this.i0;
            if (b32Var != null) {
                b32Var.Z();
                return;
            }
            return;
        }
        int topForScroll = getTopForScroll();
        j0();
        c32 c32Var2 = (c32) vd4.o(1, this.P.f);
        setHeaderTitle(c32Var2.b);
        File file2 = c32Var2.a;
        if (file2 != null) {
            g0(file2);
        } else {
            h0();
        }
        o0();
        this.T.g1(0, topForScroll);
        k0(2);
    }

    public final boolean g0(File file) {
        File file2;
        d32 d32Var;
        this.f0 = false;
        boolean canRead = file.canRead();
        z22 z22Var = this.N;
        String str = null;
        d32 d32Var2 = this.P;
        if (!canRead) {
            if ((!file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) && !file.getAbsolutePath().startsWith("/sdcard") && !file.getAbsolutePath().startsWith("/mnt/sdcard")) || Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro")) {
                l0(md6.M0(2131754706, null));
                return false;
            }
            this.g0 = file;
            d32Var2.e.clear();
            Environment.getExternalStorageState();
            pm.y(z22Var);
            this.m0 = true;
            d32Var2.f();
            return true;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                l0(md6.M0(2131743230, null));
                return false;
            }
            this.g0 = file;
            ArrayList arrayList = d32Var2.e;
            ArrayList arrayList2 = d32Var2.f;
            ArrayList arrayList3 = d32Var2.e;
            arrayList.clear();
            File k = sc4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    d32Var = d32Var2;
                } else {
                    e32 e32Var = new e32();
                    e32Var.b = file3.getName();
                    e32Var.f = file3;
                    if (file3.isDirectory()) {
                        e32Var.a = R.drawable.files_folder;
                        e32Var.c = md6.M0(2131750603, str);
                        d32Var = d32Var2;
                    } else {
                        this.f0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        e32Var.d = split.length > 1 ? split[split.length - 1] : "?";
                        d32Var = d32Var2;
                        e32Var.c = pm.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            e32Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(e32Var);
                }
                i++;
                d32Var2 = d32Var;
                str = null;
            }
            d32 d32Var3 = d32Var2;
            e32 e32Var2 = new e32();
            e32Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((c32) b50.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    e32Var2.c = md6.M0(2131750603, null);
                } else {
                    e32Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                e32Var2.c = md6.M0(2131750603, null);
            }
            e32Var2.a = R.drawable.files_folder;
            e32Var2.f = file2;
            arrayList3.add(0, e32Var2);
            if (this.g0 != null) {
                Collections.sort(d32Var3.e, new v22(this, (byte) 0));
            }
            o0();
            pm.y(z22Var);
            this.m0 = true;
            int topForScroll = getTopForScroll();
            d32Var3.f();
            this.T.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            l0(e.getLocalizedMessage());
            return false;
        }
    }

    @Override // t02
    public int getButtonsHideOffset() {
        return pm.M(62.0f);
    }

    @Override // t02
    public int getCurrentItemTop() {
        z22 z22Var = this.N;
        if (z22Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = z22Var.getChildAt(0);
        k79 k79Var = (k79) z22Var.J(childAt);
        int y = ((((int) childAt.getY()) - this.d.W.c) - pm.M(4.0f)) - pm.M(8.0f);
        if (y > 0 && k79Var != null && k79Var.b() == 0) {
            i = y;
        }
        if (y < 0 || k79Var == null || k79Var.b() != 0) {
            y = i;
        }
        return pm.M(13.0f) + y;
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(5.0f) + getListTopPadding();
    }

    @Override // t02
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // t02
    public int getSelectedItemsCount() {
        return this.l0.size() + this.j0.size();
    }

    @Override // t02
    public ArrayList<hwe> getThemeDescriptions() {
        ArrayList<hwe> arrayList = new ArrayList<>();
        arrayList.add(new hwe(this.U.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.d5));
        int i = eve.u5;
        z22 z22Var = this.N;
        arrayList.add(new hwe(z22Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(z22Var, 32, new Class[]{uba.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.V6));
        arrayList.add(new hwe(z22Var, 48, new Class[]{uba.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.U6));
        arrayList.add(new hwe(z22Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.c6));
        arrayList.add(new hwe(z22Var, 0, new Class[]{View.class}, eve.h0, (Drawable[]) null, (gwe) null, eve.X6));
        arrayList.add(new hwe(z22Var, 4, new Class[]{aea.class}, new String[]{"nameTextView"}, (Drawable[]) null, (gwe) null, eve.A6));
        arrayList.add(new hwe(z22Var, 4, new Class[]{aea.class}, new String[]{"dateTextView"}, (Drawable[]) null, (gwe) null, eve.u6));
        arrayList.add(new hwe(z22Var, TLObject.FLAG_13, new Class[]{aea.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.c7));
        arrayList.add(new hwe(z22Var, TLObject.FLAG_14, new Class[]{aea.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.e7));
        arrayList.add(new hwe(z22Var, 8, new Class[]{aea.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (gwe) null, eve.ij));
        arrayList.add(new hwe(z22Var, 40, new Class[]{aea.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (gwe) null, eve.jj));
        arrayList.add(new hwe(z22Var, 4, new Class[]{aea.class}, new String[]{"extTextView"}, (Drawable[]) null, (gwe) null, eve.kj));
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0174, code lost:
    
        if (r4 == null) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0() {
        BufferedReader bufferedReader;
        f12 f12Var;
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
            e32 e32Var = new e32();
            if (Environment.isExternalStorageRemovable()) {
                e32Var.b = md6.M0(2131745369, null);
                e32Var.a = R.drawable.files_internal;
                e32Var.c = md6.M0(2131750779, null);
            } else {
                e32Var.b = md6.M0(2131748830, null);
                e32Var.a = R.drawable.files_storage;
                e32Var.c = md6.M0(2131748832, null);
            }
            e32Var.f = Environment.getExternalStorageDirectory();
            this.P.e.add(e32Var);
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
                            if (i21.a) {
                                xc4.b(readLine);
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
                                    e32 e32Var2 = new e32();
                                    if (nextToken.toLowerCase().contains("sd")) {
                                        e32Var2.b = md6.M0(2131745369, null);
                                    } else {
                                        e32Var2.b = md6.M0(2131750778, null);
                                    }
                                    e32Var2.c = md6.M0(2131750779, null);
                                    e32Var2.a = R.drawable.files_internal;
                                    e32Var2.f = new File(nextToken);
                                    this.P.e.add(e32Var2);
                                } catch (Exception e2) {
                                    xc4.g(e2, true);
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    xc4.g(e, true);
                }
                try {
                    break;
                } catch (Exception e4) {
                    xc4.g(e4, true);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e5) {
                        xc4.g(e5, true);
                    }
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            File file = new File(a.b.getExternalFilesDir(null), "Telegram");
            if (file.exists()) {
                e32 e32Var3 = new e32();
                e32Var3.b = "Telegram";
                e32Var3.c = md6.M0(2131754194, null);
                e32Var3.a = R.drawable.files_folder;
                e32Var3.f = file;
                this.P.e.add(e32Var3);
            }
        } catch (Exception e6) {
            xc4.g(e6, true);
        }
        if (!this.u0 && ((f12Var = this.d) == null || !f12Var.L0)) {
            e32 e32Var4 = new e32();
            e32Var4.b = md6.M0(2131750364, null);
            e32Var4.c = md6.M0(2131750357, null);
            e32Var4.a = R.drawable.files_gallery;
            e32Var4.f = null;
            this.P.e.add(e32Var4);
        }
        if (this.p0) {
            e32 e32Var5 = new e32();
            e32Var5.b = md6.M0(2131753905, null);
            e32Var5.c = md6.M0(2131747916, null);
            e32Var5.a = R.drawable.files_music;
            e32Var5.f = null;
            this.P.e.add(e32Var5);
        }
        if (!((ArrayList) this.P.h).isEmpty()) {
            this.f0 = true;
        }
        pm.y(this.N);
        this.m0 = true;
        this.P.f();
    }

    @Override // t02
    public final void i() {
        zja zjaVar = this.U;
        if (zjaVar != null) {
            try {
                if (zjaVar.getSearchField() != null) {
                    zjaVar.getSearchField().setCursorColor(eve.u0(eve.d5, this.c));
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i0(View view, Object obj) {
        boolean z;
        boolean z2 = obj instanceof e32;
        ArrayList arrayList = this.k0;
        f12 f12Var = this.d;
        HashMap hashMap = this.j0;
        HashMap hashMap2 = this.l0;
        boolean z3 = false;
        if (!z2) {
            if (obj instanceof n57) {
                n57 n57Var = (n57) obj;
                jh4 jh4Var = new jh4(n57Var.j1(), n57.E0(n57Var.k));
                if (hashMap2.containsKey(jh4Var)) {
                    hashMap2.remove(jh4Var);
                } else if (hashMap2.size() < 100) {
                    hashMap2.put(jh4Var, n57Var);
                    z3 = true;
                }
                z = z3;
                if (f12Var.L0) {
                }
            }
            return false;
        }
        e32 e32Var = (e32) obj;
        File file = e32Var.f;
        if (file != null && !file.isDirectory()) {
            String absolutePath = e32Var.f.getAbsolutePath();
            if (hashMap.containsKey(absolutePath)) {
                hashMap.remove(absolutePath);
                arrayList.remove(absolutePath);
                z = false;
            } else {
                if (!e32Var.f.canRead()) {
                    l0(md6.M0(2131754706, null));
                    return false;
                }
                if (this.o0 && e32Var.e == null) {
                    l0(md6.a0("PassportUploadNotImage", null, 2131746982, new Object[0]));
                    return false;
                }
                if ((e32Var.f.length() > 2097152000 && !yhf.h(yhf.w0).p()) || e32Var.f.length() > 4194304000L) {
                    u56 u56Var = new u56(6, yhf.w0, null, f12Var.b.getContext(), f12Var.n1);
                    u56Var.H2 = true;
                    u56Var.s1();
                    u56Var.show();
                    return false;
                }
                if (this.n0 >= 0) {
                    int size = hashMap.size();
                    int i = this.n0;
                    if (size >= i) {
                        l0(md6.a0("PassportUploadMaxReached", null, 2131746983, md6.G(i, "Files", new Object[0])));
                        return false;
                    }
                }
                if ((!this.u0 || d0(e32Var.f)) && e32Var.f.length() != 0) {
                    boolean z4 = f12Var.f2;
                    hashMap.put(absolutePath, e32Var);
                    arrayList.add(absolutePath);
                    z = true;
                }
            }
            this.m0 = false;
            if (f12Var.L0) {
                if (view instanceof aea) {
                    ((aea) view).b(z, true);
                }
                f12Var.m1(z ? 1 : 2);
                return true;
            }
            if ((!hashMap.isEmpty() || !hashMap2.isEmpty()) && this.i0 != null && !this.c0) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = hashMap2.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((n57) hashMap2.get((jh4) it.next()));
                }
                this.i0.h(new ArrayList(arrayList), null, null, arrayList2, false, 0, 0L, false, 0L);
            }
            return true;
        }
        return false;
    }

    @Override // t02
    public final void j(ArrayList arrayList) {
        arrayList.add(this.d0);
        z22 z22Var = this.O;
        int indexOfChild = indexOfChild(z22Var);
        z22 z22Var2 = this.N;
        if (indexOfChild < indexOfChild(z22Var2)) {
            arrayList.add(z22Var);
            arrayList.add(z22Var2);
        } else {
            arrayList.add(z22Var2);
            arrayList.add(z22Var);
        }
    }

    public final void j0() {
        View m;
        d32 d32Var = this.Q;
        d32Var.f.clear();
        ArrayList arrayList = d32Var.f;
        d32 d32Var2 = this.P;
        arrayList.addAll(d32Var2.f);
        ArrayList arrayList2 = d32Var.e;
        arrayList2.clear();
        arrayList2.addAll(d32Var2.e);
        ArrayList arrayList3 = (ArrayList) d32Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) d32Var2.h);
        d32Var.f();
        z22 z22Var = this.O;
        z22Var.setVisibility(0);
        z22 z22Var2 = this.N;
        z22Var.setPadding(z22Var2.getPaddingLeft(), z22Var2.getPaddingTop(), z22Var2.getPaddingRight(), z22Var2.getPaddingBottom());
        h22 h22Var = this.T;
        int K0 = h22Var.K0();
        if (K0 < 0 || (m = h22Var.m(K0)) == null) {
            return;
        }
        this.R.g1(K0, m.getTop() - z22Var.getPaddingTop());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(final int i) {
        z22 z22Var;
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
            z22Var = this.N;
            if (i2 >= childCount) {
                i2 = 0;
                break;
            } else if (getChildAt(i2) == z22Var) {
                break;
            } else {
                i2++;
            }
        }
        z22 z22Var2 = this.O;
        if (i == 1) {
            M = pm.M(150.0f);
            z22Var2.setAlpha(1.0f);
            z22Var2.setScaleX(1.0f);
            z22Var2.setScaleY(1.0f);
            z22Var2.setTranslationX(0.0f);
            removeView(z22Var2);
            addView(z22Var2, i2);
            z22Var2.setVisibility(0);
            z22Var.setTranslationX(M);
            z22Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.w0 = ofFloat;
        } else {
            M = pm.M(150.0f);
            z22Var.setAlpha(0.0f);
            z22Var.setScaleX(0.95f);
            z22Var.setScaleY(0.95f);
            z22Var2.setScaleX(1.0f);
            z22Var2.setScaleY(1.0f);
            z22Var2.setTranslationX(0.0f);
            z22Var2.setAlpha(1.0f);
            removeView(z22Var2);
            addView(z22Var2, i2 + 1);
            z22Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: w22
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                l32 l32Var = l32.this;
                z22 z22Var3 = l32Var.N;
                z22 z22Var4 = l32Var.O;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    z22Var3.setTranslationX(f);
                    z22Var3.setAlpha(1.0f - floatValue);
                    z22Var3.invalidate();
                    z22Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    z22Var4.setScaleX(f2);
                    z22Var4.setScaleY(f2);
                    return;
                }
                z22Var4.setTranslationX(f);
                z22Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                z22Var4.invalidate();
                z22Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                z22Var3.setScaleX(f3);
                z22Var3.setScaleY(f3);
                z22Var4.invalidate();
            }
        });
        this.w0.addListener(new cz0(this, (byte) 18));
        ValueAnimator valueAnimator2 = this.w0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.w0.setInterpolator(q33.f);
        this.w0.start();
    }

    public final void l0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = md6.M0(R.string.AppName, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = str;
        b50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public final void m0() {
        d89 adapter = this.N.getAdapter();
        boolean z = true;
        k32 k32Var = this.S;
        if (adapter != k32Var ? this.P.b() != 1 : !(k32Var.s.isEmpty() && k32Var.T.isEmpty())) {
            z = false;
        }
        this.d0.setVisibility(z ? 0 : 8);
        n0();
    }

    public final void n0() {
        View childAt;
        y22 y22Var = this.d0;
        if (y22Var.getVisibility() != 0 || (childAt = this.N.getChildAt(0)) == null) {
            return;
        }
        float translationY = y22Var.getTranslationY();
        this.e0 = (childAt.getTop() + (y22Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        y22Var.setTranslationY(translationY);
    }

    public final void o0() {
        zja zjaVar = this.U;
        if (zjaVar == null || zjaVar.w()) {
            return;
        }
        zjaVar.setVisibility((this.x0 && (this.f0 || this.P.f.isEmpty())) ? 0 : 8);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        n0();
    }

    @Override // t02
    public final int r() {
        return 1;
    }

    @Override // t02
    public final boolean s() {
        d32 d32Var = this.P;
        if (d32Var.f.size() <= 0) {
            return false;
        }
        j0();
        c32 c32Var = (c32) vd4.o(1, d32Var.f);
        setHeaderTitle(c32Var.b);
        int topForScroll = getTopForScroll();
        File file = c32Var.a;
        if (file != null) {
            g0(file);
        } else {
            h0();
        }
        o0();
        this.T.g1(0, topForScroll);
        k0(2);
        return true;
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.o0 = z;
    }

    public void setDelegate(b32 b32Var) {
        this.i0 = b32Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.n0 = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // t02
    public final void w() {
        try {
            if (this.h0) {
                a.b.unregisterReceiver(this.v0);
                this.h0 = false;
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        this.d.k2.y(true);
        yja E = this.d.k2.E();
        E.removeView(this.V);
        E.removeView(this.U);
    }
}
