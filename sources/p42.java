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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class p42 extends x12 {
    public byte J;
    public final d42 K;
    public final d42 L;
    public final h42 M;
    public final h42 N;
    public final qf4 O;
    public final o42 P;
    public final l32 Q;
    public final sqa R;
    public final sqa S;
    public final sj4 T;
    public AnimatorSet U;
    public final rm4 V;
    public boolean W;
    public final c42 a0;
    public float b0;
    public boolean c0;
    public File d0;
    public boolean e0;
    public f42 f0;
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
    public final zj s0;
    public ValueAnimator t0;
    public boolean u0;

    public p42(int i, j22 j22Var, atb atbVar, Context context) {
        super(j22Var, atbVar, context);
        Cursor cursor;
        final byte b = 0;
        this.e0 = false;
        this.g0 = new HashMap();
        this.h0 = new ArrayList();
        this.i0 = new HashMap();
        this.k0 = -1;
        this.o0 = -1;
        byte b2 = 3;
        this.s0 = new zj(this, b2);
        h42 h42Var = new h42(this, context);
        this.M = h42Var;
        final byte b3 = 1;
        this.m0 = i == 1;
        byte b4 = 2;
        boolean z = i == 2;
        this.r0 = z;
        this.q0 = wja.I0;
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
                            if (j <= fg7.s1(dgc.t0).l4.b1.f() * 1000) {
                                try {
                                    if (j2 <= fg7.s1(dgc.t0).l4.a1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        i42 i42Var = new i42();
                                        i42Var.b = file.getName();
                                        i42Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        i42Var.d = split.length > 1 ? split[split.length - 1] : "?";
                                        i42Var.c = gl.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            i42Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.M.h).add(i42Var);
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
                    zd4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) h42Var.h, new z32(this, (byte) 1));
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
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
        rqa F = this.d.h2.F();
        sqa a = F.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new b20(this, b4);
        this.R = a;
        a.setSearchFieldHint(ue6.M0(2131745551, null));
        a.setContentDescription(ue6.M0(2131745551, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = etb.j5;
        cub.X(searchField, i2, atbVar);
        cub.v(searchField, i2, atbVar);
        cub.D(searchField, etb.Me, atbVar);
        sqa a2 = F.a(6, this.q0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        this.S = a2;
        a2.setContentDescription(ue6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        rm4 rm4Var = new rm4(context, atbVar);
        this.V = rm4Var;
        addView(rm4Var);
        c42 c42Var = new c42(this, context, rm4Var, atbVar);
        this.a0 = c42Var;
        addView(c42Var, vxe.c(-1.0f, -1));
        c42Var.setVisibility(8);
        c42Var.setOnTouchListener(new q02((byte) 1));
        d42 d42Var = new d42(this, context, atbVar, (byte) 0);
        this.L = d42Var;
        d42Var.setSectionsType(2);
        d42Var.setVerticalScrollBarEnabled(false);
        qf4 qf4Var = new qf4(gl.M(56.0f), 0, d42Var);
        this.O = qf4Var;
        d42Var.setLayoutManager(qf4Var);
        d42Var.setClipToPadding(false);
        h42 h42Var2 = new h42(this, context);
        this.N = h42Var2;
        d42Var.setAdapter(h42Var2);
        addView(d42Var, vxe.c(-1.0f, -1));
        d42Var.setVisibility(8);
        d42 d42Var2 = new d42(this, context, atbVar, (byte) 1);
        this.K = d42Var2;
        d42Var2.x1();
        setBlur3Capture(d42Var2);
        this.r = true;
        this.n = true;
        d42Var2.setSectionsType(2);
        d42Var2.setVerticalScrollBarEnabled(false);
        l32 l32Var = new l32(this, gl.M(56.0f) + this.d.T.c, d42Var2, b3);
        this.Q = l32Var;
        d42Var2.setLayoutManager(l32Var);
        d42Var2.setClipToPadding(false);
        d42Var2.setAdapter(this.M);
        addView(d42Var2, vxe.c(-1.0f, -1));
        this.P = new o42(this, context);
        d42Var2.setOnScrollListener(new y(this, (byte) 20));
        d42Var2.setOnItemClickListener(new ib9(this) { // from class: y32
            public final /* synthetic */ p42 b;

            {
                this.b = this;
            }

            @Override // ib9
            public final void c(int i3, View view) {
                byte b5 = b;
                p42 p42Var = this.b;
                switch (b5) {
                    case 0:
                        p42Var.e0(i3, view);
                        break;
                    default:
                        sj4 sj4Var = p42Var.T;
                        sj4Var.M0(true);
                        o42 o42Var = p42Var.P;
                        ArrayList arrayList = sj4Var.f3;
                        qj4 qj4Var = arrayList.isEmpty() ? sj4.k3[i3] : (qj4) arrayList.get(i3);
                        j22 j22Var2 = o42Var.Y.d;
                        ArrayList arrayList2 = o42Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (qj4Var.b((qj4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(qj4Var);
                        j22Var2.h2.setSearchFilter(qj4Var);
                        j22Var2.h2.setSearchFieldText("");
                        o42Var.a0(null, null, true);
                        break;
                }
            }
        });
        d42Var2.setOnItemLongClickListener(new fe1((Object) this, (byte) 16));
        sj4 sj4Var = new sj4(context, atbVar);
        this.T = sj4Var;
        sj4Var.setOnItemClickListener(new ib9(this) { // from class: y32
            public final /* synthetic */ p42 b;

            {
                this.b = this;
            }

            @Override // ib9
            public final void c(int i3, View view) {
                byte b5 = b3;
                p42 p42Var = this.b;
                switch (b5) {
                    case 0:
                        p42Var.e0(i3, view);
                        break;
                    default:
                        sj4 sj4Var2 = p42Var.T;
                        sj4Var2.M0(true);
                        o42 o42Var = p42Var.P;
                        ArrayList arrayList = sj4Var2.f3;
                        qj4 qj4Var = arrayList.isEmpty() ? sj4.k3[i3] : (qj4) arrayList.get(i3);
                        j22 j22Var2 = o42Var.Y.d;
                        ArrayList arrayList2 = o42Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (qj4Var.b((qj4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(qj4Var);
                        j22Var2.h2.setSearchFilter(qj4Var);
                        j22Var2.h2.setSearchFieldText("");
                        o42Var.a0(null, null, true);
                        break;
                }
            }
        });
        cub.h(etb.h5, atbVar, sj4Var);
        addView(sj4Var, vxe.e(-1, 44, 48));
        sj4Var.setTranslationY(-gl.M(44.0f));
        sj4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        d42 d42Var = this.K;
        View childAt = d42Var.getChildAt(0);
        zc9 H = d42Var.H(childAt);
        int i = -d42Var.getPaddingTop();
        return (H == null || H.b() != 0) ? i : childAt.getTop() + i;
    }

    @Override // x12
    public final void A(boolean z) {
        this.u0 = z;
        this.S.setVisibility(z ? 0 : 8);
        if (z) {
            n0();
        } else {
            this.R.setVisibility(8);
        }
    }

    @Override // x12
    public final void J(int i) {
        if (i == 6) {
            wja.I0 = !wja.I0;
            SharedPreferences.Editor edit = fg7.e1().edit();
            edit.putBoolean("sortFilesByName", wja.I0);
            edit.apply();
            this.q0 = wja.I0;
            h42 h42Var = this.M;
            Collections.sort((ArrayList) h42Var.h, new z32(this, (byte) 1));
            if (this.d0 != null) {
                Collections.sort(h42Var.e, new z32(this, (byte) 0));
            }
            h42Var.f();
            this.S.setIcon(this.q0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        }
    }

    @Override // x12
    public final void N(int i, int i2) {
        int M;
        j22 j22Var = this.d;
        lqa lqaVar = j22Var.h2;
        s12 s12Var = j22Var.y2;
        boolean z = lqaVar.N || s12Var.Q() > gl.M(20.0f);
        j22Var.J = !z;
        if (z || s12Var.Q() > gl.M(20.0f)) {
            M = gl.M(56.0f);
        } else {
            M = (j22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - gl.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        }
        this.K.w1(0, M + j22Var.T.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.T.getLayoutParams()).topMargin = j22Var.N0() + j22Var.T.c;
    }

    @Override // x12
    public final void O() {
        h42 h42Var = this.M;
        if (h42Var != null) {
            h42Var.f();
        }
        o42 o42Var = this.P;
        if (o42Var != null) {
            o42Var.f();
        }
    }

    @Override // x12
    public final void T(x12 x12Var) {
        this.g0.clear();
        this.i0.clear();
        this.P.S.clear();
        this.h0.clear();
        this.M.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(ue6.M0(2131745372, null));
        this.Q.g1(0, 0);
    }

    @Override // x12
    public final void V() {
        this.K.C0(0);
    }

    @Override // x12
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.g0.size();
        HashMap hashMap = this.i0;
        if ((size == 0 && hashMap.size() == 0) || this.f0 == null || this.W) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((z77) hashMap.get((ri4) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList(this.h0);
        j22 j22Var = this.d;
        CharSequence[] charSequenceArr = {j22Var.j0().getText()};
        final ArrayList Y = nv6.d0(j22Var.N2).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return ij.Y(j22Var.N2, j22Var.k0(), j22Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new vhc() { // from class: x32
            @Override // vhc
            public final void a(Object obj) {
                p42 p42Var = p42.this;
                p42Var.W = true;
                p42Var.f0.k(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                p42Var.d.W(true);
            }
        }, 0L);
    }

    @Override // x12
    public final boolean Z() {
        return false;
    }

    public final void c0(File file) {
        File[] listFiles = file.listFiles();
        File k = ud4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    i42 i42Var = new i42();
                    i42Var.b = file2.getName();
                    i42Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    i42Var.d = split.length > 1 ? split[split.length - 1] : "?";
                    i42Var.c = gl.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        i42Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.M.h).add(i42Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ud4.E(file));
        if (file.length() == 0 || mimeTypeFromExtension == null || !rr9.i.contains(mimeTypeFromExtension)) {
            new p31(this.d.b, null).u(ue6.a0("InvalidFormatError", null, 2131748927, new Object[0]), ue6.M0(2131751060, null), null).j();
            return false;
        }
        if (file.length() > fg7.s1(dgc.t0).l4.a1.f()) {
            new p31(this.d.b, null).u(ue6.a0("TooLargeError", null, 2131743683, new Object[0]), ue6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(fg7.s1(dgc.t0).l4.a1.f() / 1024)), null).j();
            return false;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception unused) {
            i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i <= fg7.s1(dgc.t0).l4.b1.f() * 1000) {
            return true;
        }
        new p31(this.d.b, null).u(ue6.a0("TooLongError", null, 2131743682, new Object[0]), ue6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(fg7.s1(dgc.t0).l4.b1.f())), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        int i2;
        cc9 adapter = this.K.getAdapter();
        h42 h42Var = this.M;
        if (adapter == h42Var) {
            O = h42Var.E(i);
        } else {
            o42 o42Var = this.P;
            O = o42Var.O(o42Var.S(i), o42Var.Q(i));
        }
        if (!(O instanceof i42)) {
            h0(view, O);
            return;
        }
        i42 i42Var = (i42) O;
        File file = i42Var.f;
        boolean isExternalStorageManager = Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : false;
        if (!r11.b && (((i2 = i42Var.a) == R.drawable.files_storage || i2 == R.drawable.files_internal) && !isExternalStorageManager)) {
            j22 j22Var = this.d;
            s12 s12Var = j22Var.y2;
            atb atbVar = j22Var.a;
            int i3 = j22Var.N2;
            if (j22Var.L2 == null || j22Var.L0 - j22Var.M0 >= 0) {
                this.f0.z();
                return;
            } else if (fg7.s1(i3).M3() || fg7.s1(i3).l4.q1.f() <= j22Var.M0) {
                psb.y(null, 2131743682, new p31(s12Var, atbVar), atbVar);
                return;
            } else {
                new p31(s12Var, atbVar).f(fg7.s1(i3).l4.q1.f(), new gr0(j22Var, (byte) 8)).j();
                return;
            }
        }
        if (file != null) {
            if (!file.isDirectory()) {
                h0(view, i42Var);
                return;
            }
            g42 g42Var = new g42();
            View childAt = this.K.getChildAt(0);
            zc9 H = this.K.H(childAt);
            if (H != null) {
                H.b();
                childAt.getTop();
                g42Var.a = this.d0;
                g42Var.b = getHeaderTitle() != null ? getHeaderTitle().toString() : null;
                i0();
                this.M.f.add(g42Var);
                if (!f0(file)) {
                    this.M.f.remove(g42Var);
                    return;
                } else {
                    j0(1);
                    setHeaderTitle(i42Var.b);
                    return;
                }
            }
            return;
        }
        int i4 = i42Var.a;
        if (i4 == R.drawable.files_gallery) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            e eVar = this.d.k1;
            ov1 ov1Var = eVar instanceof ov1 ? (ov1) eVar : null;
            dp dpVar = new dp((byte) 4);
            dpVar.q(nw4.n != null ? nw4.n.d : null, new x22((byte) 5));
            ud8 ud8Var = new ud8(0, (hr6) dpVar.f, hashMap, arrayList, 0, ov1Var != null, ov1Var, false);
            ud8Var.m0 = true;
            ud8Var.t0 = new u07(this, hashMap, arrayList);
            ud8Var.k0(this.k0, false);
            e eVar2 = this.d.k1;
            if (eVar2 != null) {
                eVar2.presentFragment(ud8Var);
            } else {
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(ud8Var);
                }
            }
            this.d.W(true);
            return;
        }
        if (i4 == R.drawable.files_music) {
            f42 f42Var = this.f0;
            if (f42Var != null) {
                f42Var.T();
                return;
            }
            return;
        }
        int topForScroll = getTopForScroll();
        i0();
        g42 g42Var2 = (g42) nf4.m(1, this.M.f);
        setHeaderTitle(g42Var2.b);
        File file2 = g42Var2.a;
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
        h42 h42Var;
        this.c0 = false;
        boolean canRead = file.canRead();
        d42 d42Var = this.K;
        String str = null;
        h42 h42Var2 = this.M;
        if (!canRead) {
            if ((!file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) && !file.getAbsolutePath().startsWith("/sdcard") && !file.getAbsolutePath().startsWith("/mnt/sdcard")) || Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro")) {
                k0(ue6.M0(2131754706, null));
                return false;
            }
            this.d0 = file;
            h42Var2.e.clear();
            Environment.getExternalStorageState();
            gl.y(d42Var);
            this.j0 = true;
            h42Var2.f();
            return true;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(ue6.M0(2131743521, null));
                return false;
            }
            this.d0 = file;
            ArrayList arrayList = h42Var2.e;
            ArrayList arrayList2 = h42Var2.f;
            ArrayList arrayList3 = h42Var2.e;
            arrayList.clear();
            File k = ud4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    h42Var = h42Var2;
                } else {
                    i42 i42Var = new i42();
                    i42Var.b = file3.getName();
                    i42Var.f = file3;
                    if (file3.isDirectory()) {
                        i42Var.a = R.drawable.files_folder;
                        i42Var.c = ue6.M0(2131750637, str);
                        h42Var = h42Var2;
                    } else {
                        this.c0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        i42Var.d = split.length > 1 ? split[split.length - 1] : "?";
                        h42Var = h42Var2;
                        i42Var.c = gl.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            i42Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(i42Var);
                }
                i++;
                h42Var2 = h42Var;
                str = null;
            }
            h42 h42Var3 = h42Var2;
            i42 i42Var2 = new i42();
            i42Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((g42) m00.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    i42Var2.c = ue6.M0(2131750637, null);
                } else {
                    i42Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                i42Var2.c = ue6.M0(2131750637, null);
            }
            i42Var2.a = R.drawable.files_folder;
            i42Var2.f = file2;
            arrayList3.add(0, i42Var2);
            if (this.d0 != null) {
                Collections.sort(h42Var3.e, new z32(this, (byte) 0));
            }
            n0();
            gl.y(d42Var);
            this.j0 = true;
            int topForScroll = getTopForScroll();
            h42Var3.f();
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
        j22 j22Var;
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
            i42 i42Var = new i42();
            if (Environment.isExternalStorageRemovable()) {
                i42Var.b = ue6.M0(2131745555, null);
                i42Var.a = R.drawable.files_internal;
                i42Var.c = ue6.M0(2131750813, null);
            } else {
                i42Var.b = ue6.M0(2131748934, null);
                i42Var.a = R.drawable.files_storage;
                i42Var.c = ue6.M0(2131748936, null);
            }
            i42Var.f = Environment.getExternalStorageDirectory();
            this.M.e.add(i42Var);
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
                            if (r11.a) {
                                zd4.b(readLine);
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
                                    i42 i42Var2 = new i42();
                                    if (nextToken.toLowerCase().contains("sd")) {
                                        i42Var2.b = ue6.M0(2131745555, null);
                                    } else {
                                        i42Var2.b = ue6.M0(2131750812, null);
                                    }
                                    i42Var2.c = ue6.M0(2131750813, null);
                                    i42Var2.a = R.drawable.files_internal;
                                    i42Var2.f = new File(nextToken);
                                    this.M.e.add(i42Var2);
                                } catch (Exception e2) {
                                    zd4.g(e2, true);
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    zd4.g(e, true);
                }
                try {
                    break;
                } catch (Exception e4) {
                    zd4.g(e4, true);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e5) {
                        zd4.g(e5, true);
                    }
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            File file = new File(a.b.getExternalFilesDir(null), "Telegram");
            if (file.exists()) {
                i42 i42Var3 = new i42();
                i42Var3.b = "Telegram";
                i42Var3.c = ue6.M0(2131754226, null);
                i42Var3.a = R.drawable.files_folder;
                i42Var3.f = file;
                this.M.e.add(i42Var3);
            }
        } catch (Exception e6) {
            zd4.g(e6, true);
        }
        if (!this.r0 && ((j22Var = this.d) == null || !j22Var.I0)) {
            i42 i42Var4 = new i42();
            i42Var4.b = ue6.M0(2131750437, null);
            i42Var4.c = ue6.M0(2131750430, null);
            i42Var4.a = R.drawable.files_gallery;
            i42Var4.f = null;
            this.M.e.add(i42Var4);
        }
        if (this.m0) {
            i42 i42Var5 = new i42();
            i42Var5.b = ue6.M0(2131753937, null);
            i42Var5.c = ue6.M0(2131748058, null);
            i42Var5.a = R.drawable.files_music;
            i42Var5.f = null;
            this.M.e.add(i42Var5);
        }
        if (!((ArrayList) this.M.h).isEmpty()) {
            this.c0 = true;
        }
        gl.y(this.K);
        this.j0 = true;
        this.M.f();
    }

    @Override // x12
    public int getButtonsHideOffset() {
        return gl.M(62.0f);
    }

    @Override // x12
    public int getCurrentItemTop() {
        d42 d42Var = this.K;
        if (d42Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = d42Var.getChildAt(0);
        eb9 eb9Var = (eb9) d42Var.H(childAt);
        int y = ((((int) childAt.getY()) - this.d.T.c) - gl.M(4.0f)) - gl.M(8.0f);
        if (y > 0 && eb9Var != null && eb9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || eb9Var == null || eb9Var.b() != 0) {
            y = i;
        }
        return gl.M(13.0f) + y;
    }

    @Override // x12
    public int getFirstOffset() {
        return gl.M(5.0f) + getListTopPadding();
    }

    @Override // x12
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // x12
    public int getSelectedItemsCount() {
        return this.i0.size() + this.g0.size();
    }

    @Override // x12
    public ArrayList<eub> getThemeDescriptions() {
        ArrayList<eub> arrayList = new ArrayList<>();
        arrayList.add(new eub(this.R.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.j5));
        int i = etb.A5;
        d42 d42Var = this.K;
        arrayList.add(new eub(d42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(d42Var, 32, new Class[]{pha.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.b7));
        arrayList.add(new eub(d42Var, 48, new Class[]{pha.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.a7));
        arrayList.add(new eub(d42Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.i6));
        arrayList.add(new eub(d42Var, 0, new Class[]{View.class}, etb.j0, (Drawable[]) null, (dub) null, etb.d7));
        arrayList.add(new eub(d42Var, 4, new Class[]{yja.class}, new String[]{"nameTextView"}, (Drawable[]) null, (dub) null, etb.G6));
        arrayList.add(new eub(d42Var, 4, new Class[]{yja.class}, new String[]{"dateTextView"}, (Drawable[]) null, (dub) null, etb.A6));
        arrayList.add(new eub(d42Var, TLObject.FLAG_13, new Class[]{yja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.i7));
        arrayList.add(new eub(d42Var, TLObject.FLAG_14, new Class[]{yja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.k7));
        arrayList.add(new eub(d42Var, 8, new Class[]{yja.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (dub) null, etb.qj));
        arrayList.add(new eub(d42Var, 40, new Class[]{yja.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (dub) null, etb.rj));
        arrayList.add(new eub(d42Var, 4, new Class[]{yja.class}, new String[]{"extTextView"}, (Drawable[]) null, (dub) null, etb.sj));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h0(View view, Object obj) {
        boolean z;
        boolean z2 = obj instanceof i42;
        ArrayList arrayList = this.h0;
        j22 j22Var = this.d;
        HashMap hashMap = this.g0;
        HashMap hashMap2 = this.i0;
        boolean z3 = false;
        if (!z2) {
            if (obj instanceof z77) {
                z77 z77Var = (z77) obj;
                ri4 ri4Var = new ri4(z77Var.e1(), z77.B0(z77Var.k));
                if (hashMap2.containsKey(ri4Var)) {
                    hashMap2.remove(ri4Var);
                } else if (hashMap2.size() < 100) {
                    hashMap2.put(ri4Var, z77Var);
                    z3 = true;
                }
                z = z3;
                if (j22Var.I0) {
                }
            }
            return false;
        }
        i42 i42Var = (i42) obj;
        File file = i42Var.f;
        if (file != null && !file.isDirectory()) {
            String absolutePath = i42Var.f.getAbsolutePath();
            if (hashMap.containsKey(absolutePath)) {
                hashMap.remove(absolutePath);
                arrayList.remove(absolutePath);
                z = false;
            } else {
                if (!i42Var.f.canRead()) {
                    k0(ue6.M0(2131754706, null));
                    return false;
                }
                if (this.l0 && i42Var.e == null) {
                    k0(ue6.a0("PassportUploadNotImage", null, 2131747164, new Object[0]));
                    return false;
                }
                if ((i42Var.f.length() > 2097152000 && !dgc.h(dgc.t0).p()) || i42Var.f.length() > 4194304000L) {
                    o76 o76Var = new o76(6, dgc.t0, null, j22Var.b.getContext(), j22Var.k1);
                    o76Var.E2 = true;
                    o76Var.r1();
                    o76Var.show();
                    return false;
                }
                if (this.k0 >= 0) {
                    int size = hashMap.size();
                    int i = this.k0;
                    if (size >= i) {
                        k0(ue6.a0("PassportUploadMaxReached", null, 2131747165, ue6.G(i, "Files", new Object[0])));
                        return false;
                    }
                }
                if ((!this.r0 || d0(i42Var.f)) && i42Var.f.length() != 0) {
                    boolean z4 = j22Var.c2;
                    hashMap.put(absolutePath, i42Var);
                    arrayList.add(absolutePath);
                    z = true;
                }
            }
            this.j0 = false;
            if (j22Var.I0) {
                if (view instanceof yja) {
                    ((yja) view).b(z, true);
                }
                j22Var.m1(z ? 1 : 2);
                return true;
            }
            if ((!hashMap.isEmpty() || !hashMap2.isEmpty()) && this.f0 != null && !this.W) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = hashMap2.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((z77) hashMap2.get((ri4) it.next()));
                }
                this.f0.k(new ArrayList(arrayList), null, null, arrayList2, false, 0, 0L, false, 0L);
            }
            return true;
        }
        return false;
    }

    @Override // x12
    public final void i() {
        sqa sqaVar = this.R;
        if (sqaVar != null) {
            try {
                if (sqaVar.getSearchField() != null) {
                    sqaVar.getSearchField().setCursorColor(etb.v0(etb.j5, this.c));
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        h42 h42Var = this.N;
        h42Var.f.clear();
        ArrayList arrayList = h42Var.f;
        h42 h42Var2 = this.M;
        arrayList.addAll(h42Var2.f);
        ArrayList arrayList2 = h42Var.e;
        arrayList2.clear();
        arrayList2.addAll(h42Var2.e);
        ArrayList arrayList3 = (ArrayList) h42Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) h42Var2.h);
        h42Var.f();
        d42 d42Var = this.L;
        d42Var.setVisibility(0);
        d42 d42Var2 = this.K;
        d42Var.setPadding(d42Var2.getPaddingLeft(), d42Var2.getPaddingTop(), d42Var2.getPaddingRight(), d42Var2.getPaddingBottom());
        l32 l32Var = this.Q;
        int K0 = l32Var.K0();
        if (K0 < 0 || (m = l32Var.m(K0)) == null) {
            return;
        }
        this.O.g1(K0, m.getTop() - d42Var.getPaddingTop());
    }

    @Override // x12
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        d42 d42Var = this.L;
        int indexOfChild = indexOfChild(d42Var);
        d42 d42Var2 = this.K;
        if (indexOfChild < indexOfChild(d42Var2)) {
            arrayList.add(d42Var);
            arrayList.add(d42Var2);
        } else {
            arrayList.add(d42Var2);
            arrayList.add(d42Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(final int i) {
        d42 d42Var;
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
            d42Var = this.K;
            if (i2 >= childCount) {
                i2 = 0;
                break;
            } else if (getChildAt(i2) == d42Var) {
                break;
            } else {
                i2++;
            }
        }
        d42 d42Var2 = this.L;
        if (i == 1) {
            M = gl.M(150.0f);
            d42Var2.setAlpha(1.0f);
            d42Var2.setScaleX(1.0f);
            d42Var2.setScaleY(1.0f);
            d42Var2.setTranslationX(0.0f);
            removeView(d42Var2);
            addView(d42Var2, i2);
            d42Var2.setVisibility(0);
            d42Var.setTranslationX(M);
            d42Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.t0 = ofFloat;
        } else {
            M = gl.M(150.0f);
            d42Var.setAlpha(0.0f);
            d42Var.setScaleX(0.95f);
            d42Var.setScaleY(0.95f);
            d42Var2.setScaleX(1.0f);
            d42Var2.setScaleY(1.0f);
            d42Var2.setTranslationX(0.0f);
            d42Var2.setAlpha(1.0f);
            removeView(d42Var2);
            addView(d42Var2, i2 + 1);
            d42Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.t0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a42
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                p42 p42Var = p42.this;
                d42 d42Var3 = p42Var.K;
                d42 d42Var4 = p42Var.L;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    d42Var3.setTranslationX(f);
                    d42Var3.setAlpha(1.0f - floatValue);
                    d42Var3.invalidate();
                    d42Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    d42Var4.setScaleX(f2);
                    d42Var4.setScaleY(f2);
                    return;
                }
                d42Var4.setTranslationX(f);
                d42Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                d42Var4.invalidate();
                d42Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                d42Var3.setScaleX(f3);
                d42Var3.setScaleY(f3);
                d42Var4.invalidate();
            }
        });
        this.t0.addListener(new n81((Object) this, (byte) 16));
        ValueAnimator valueAnimator2 = this.t0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.t0.setInterpolator(q53.f);
        this.t0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = ue6.M0(R.string.AppName, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = str;
        m00.u(null, 2131747545, alertDialog$Builder, null);
    }

    public final void l0() {
        cc9 adapter = this.K.getAdapter();
        boolean z = true;
        o42 o42Var = this.P;
        if (adapter != o42Var ? this.M.b() != 1 : !(o42Var.s.isEmpty() && o42Var.Q.isEmpty())) {
            z = false;
        }
        this.a0.setVisibility(z ? 0 : 8);
        m0();
    }

    public final void m0() {
        View childAt;
        c42 c42Var = this.a0;
        if (c42Var.getVisibility() != 0 || (childAt = this.K.getChildAt(0)) == null) {
            return;
        }
        float translationY = c42Var.getTranslationY();
        this.b0 = (childAt.getTop() + (c42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        c42Var.setTranslationY(translationY);
    }

    public final void n0() {
        sqa sqaVar = this.R;
        if (sqaVar == null || sqaVar.w()) {
            return;
        }
        sqaVar.setVisibility((this.u0 && (this.c0 || this.M.f.isEmpty())) ? 0 : 8);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    @Override // x12
    public final int q() {
        return 1;
    }

    @Override // x12
    public final boolean r() {
        h42 h42Var = this.M;
        if (h42Var.f.size() <= 0) {
            return false;
        }
        i0();
        g42 g42Var = (g42) nf4.m(1, h42Var.f);
        setHeaderTitle(g42Var.b);
        int topForScroll = getTopForScroll();
        File file = g42Var.a;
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

    public void setDelegate(f42 f42Var) {
        this.f0 = f42Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.k0 = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // x12
    public final void w() {
        try {
            if (this.e0) {
                a.b.unregisterReceiver(this.s0);
                this.e0 = false;
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        this.d.h2.x(true);
        rqa F = this.d.h2.F();
        F.removeView(this.S);
        F.removeView(this.R);
    }
}
