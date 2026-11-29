// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class dha extends my0 implements kp7 {
    public static final /* synthetic */ int T2 = 0;
    public final ega A1;
    public TL_stories.StoryItem A2;
    public final ega B1;
    public gs5 B2;
    public final m75 C1;
    public int C2;
    public final m75 D1;
    public boolean D2;
    public final ve4 E1;
    public m8 E2;
    public final wga F1;
    public int F2;
    public final bha G1;
    public boolean G2;
    public final aha H1;
    public boolean H2;
    public final ArrayList I1;
    public int I2;
    public final String[] J1;
    public final as3 J2;
    public final byte K1;
    public final h15 K2;
    public final v5b L1;
    public final lm0 L2;
    public final Drawable M1;
    public final lm0 M2;
    public final View[] N1;
    public final lm0 N2;
    public final AnimatorSet[] O1;
    public final ms0 O2;
    public final zj6 P1;
    public final jm0 P2;
    public final HashMap Q1;
    public final rm0 Q2;
    public final rga R1;
    public final jm0 R2;
    public int S1;
    public boolean S2;
    public boolean T1;
    public final boolean U1;
    public boolean V1;
    public final int W1;
    public final FrameLayout X1;
    public final LinearLayout Y1;
    public final vh2 Z1;
    public final zv1 a2;
    public final Activity b2;
    public final boolean c2;
    public boolean d2;
    public final TextPaint e2;
    public TLRPC.TL_exportedMessageLink f2;
    public boolean g2;
    public boolean h2;
    public final boolean i2;
    public final String[] j2;
    public int k2;
    public final FrameLayout l1;
    public int l2;
    public final hga m1;
    public boolean m2;
    public final iga n1;
    public tga n2;
    public final kj3 o1;
    public float o2;
    public final hga p1;
    public float p2;
    public final FrameLayout q1;
    public float q2;
    public float r1;
    public ValueAnimator r2;
    public final fi9 s1;
    public final x89 s2;
    public final FrameLayout t1;
    public final tr4 t2;
    public final yoa u1;
    public final a u2;
    public final FrameLayout v1;
    public boolean v2;
    public final FrameLayout w1;
    public qsa w2;
    public final LinearLayout x1;
    public TLRPC.Dialog x2;
    public AnimatorSet y1;
    public final pga y2;
    public final u99 z1;
    public ArrayList z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dha(Context context, zv1 zv1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, wqb wqbVar) {
        super(1, wqbVar, context, true);
        byte b;
        int i;
        float f;
        ega egaVar;
        ega egaVar2;
        float f2;
        LinearLayout linearLayout;
        int i2;
        byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.J1 = strArr;
        this.N1 = new View[2];
        this.O1 = new AnimatorSet[2];
        this.P1 = new zj6();
        this.Q1 = new HashMap();
        this.S1 = -1;
        final byte b4 = 0;
        this.T1 = false;
        new Paint(1);
        this.e2 = new TextPaint(1);
        String[] strArr2 = new String[2];
        this.j2 = strArr2;
        this.z2 = new ArrayList();
        byte b5 = 4;
        int i3 = 4;
        while (true) {
            b = 12;
            if (i3 >= 32) {
                i = 80;
                break;
            }
            i = (1 << i3) - 12;
            if (80 <= i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = i / 8;
        long[] jArr = new long[i4];
        Object[] objArr = new Object[i4];
        this.B2 = gs5.e;
        this.C2 = 4;
        this.D2 = true;
        this.F2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        hm.S(getWindow());
        h15 d = this.X0.d(new yfa(this, b5));
        this.K2 = d;
        if (Build.VERSION.SDK_INT < 31 || !rha.f()) {
            this.J2 = null;
            lm0 lm0Var = new lm0(d, d, d);
            lm0Var.j = this.X0;
            this.M2 = lm0Var;
            this.L2 = lm0Var;
            this.N2 = lm0Var;
        } else {
            as3 as3Var = new as3(false);
            this.J2 = as3Var;
            this.X0.a(as3Var);
            k15 k15Var = new k15(d);
            k15Var.f = d;
            k15Var.d = as3Var;
            k15Var.e = -2;
            k15 k15Var2 = new k15(d);
            k15Var2.f = d;
            k15Var2.d = as3Var;
            k15Var2.e = -3;
            lm0 lm0Var2 = new lm0(k15Var, k15Var, k15Var);
            this.L2 = lm0Var2;
            lm0Var2.k = true;
            int L = ga6.e(262144) ? hm.L(8.0f) : hm.L(48.0f);
            lm0Var2.d = L;
            lm0Var2.e = L;
            lm0Var2.j = this.X0;
            lm0 lm0Var3 = new lm0(k15Var2, k15Var2, k15Var2);
            this.M2 = lm0Var3;
            lm0Var3.k = true;
            int L2 = hm.L(48.0f);
            lm0Var3.d = L2;
            lm0Var3.e = L2;
            o05 o05Var = this.X0;
            lm0Var3.j = o05Var;
            lm0 lm0Var4 = new lm0(d, d, d);
            this.N2 = lm0Var4;
            lm0Var4.j = o05Var;
        }
        this.J0 = wqbVar;
        this.U1 = z4;
        this.b2 = hm.W(context);
        this.c2 = z3;
        byte b6 = 3;
        if (z3) {
            this.J0 = new e73(b6);
        }
        d.a(brb.v0(brb.d6, this.J0));
        this.a2 = zv1Var;
        Drawable e = b10.e(context, R.drawable.sheet_shadow_round);
        this.M1 = e;
        int i5 = brb.h5;
        this.b0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(brb.v0(i5, this.J0), PorterDuff.Mode.MULTIPLY));
        this.y = true;
        this.W = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            s67 s67Var = (s67) arrayList.get(0);
            String q = fh3.q(ye7.t1(this.a).c2(s67.B0(s67Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                ow6.u(sb, ye7.t1(this.a).N2, "/", q, "/");
                sb.append(s67Var.e1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && s67Var.z2()) {
                    strArr2[0] = b10.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.I1 = arrayList;
        this.H1 = new aha(this, context);
        this.i2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.G = true;
        this.z0 = new tu(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                s67 s67Var2 = (s67) this.I1.get(i6);
                if (s67Var2.C4()) {
                    this.K1 = (byte) 3;
                } else if (s67Var2.S3()) {
                    byte b7 = s67Var2.Y3() ? (byte) 2 : (byte) 1;
                    this.K1 = b7;
                    if (b7 == 2) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (z) {
            this.g2 = true;
            TLRPC.TL_channels_exportMessageLink tL_channels_exportMessageLink = new TLRPC.TL_channels_exportMessageLink();
            tL_channels_exportMessageLink.id = ((s67) arrayList.get(0)).e1();
            tL_channels_exportMessageLink.channel = ye7.t1(this.a).i1(((s67) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new un7(this, context, (byte) 27));
        }
        pga pgaVar = new pga(this, context);
        this.y2 = pgaVar;
        this.b = pgaVar;
        pgaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.u0;
        viewGroup.setPadding(i7, 0, i7, this.B2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.l1 = frameLayout;
        frameLayout.setBackground(new qga(this));
        if (this.c2 && this.j2[1] != null) {
            rga rgaVar = new rga(this, context);
            this.R1 = rgaVar;
            frameLayout.addView(rgaVar, dve.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        tr4 tr4Var = new tr4(context, this.J0);
        this.t2 = tr4Var;
        jga jgaVar = new jga(this, b2);
        l7 l7Var = tr4Var.r;
        l7Var.addTextChangedListener(jgaVar);
        l7Var.setHint(nd6.M0(2131745136, null));
        l7Var.setOnEditorActionListener(new j(this, (byte) 25));
        tr4Var.setCloseButtonOnClickListener(new zfa(this, b4));
        frameLayout.addView(tr4Var, dve.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.u2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = brb.j5;
        asb.l(aVar, 5, i8, this.J0);
        asb.l(aVar, 6, brb.q5, this.J0);
        asb.l(aVar, 1, brb.z6, null);
        asb.l(aVar, 3, brb.u8, null);
        aVar.setActionBarMenuOnItemClick(new eq8(this, (byte) 16));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, dve.e(-1, 58, 83));
        u99 u99Var = new u99(context, this.J0);
        this.z1 = u99Var;
        m75 m75Var = new m75(4);
        this.D1 = m75Var;
        u99Var.setLayoutManager(m75Var);
        m75Var.O = new fga(this, b3);
        u99Var.setOnScrollListener(new gga(this, b3));
        bha bhaVar = new bha(this, context);
        this.G1 = bhaVar;
        u99Var.setAdapter(bhaVar);
        int i9 = brb.A5;
        asb.l(u99Var, 21, i9, this.J0);
        u99Var.setVerticalScrollBarEnabled(false);
        u99Var.setHorizontalScrollBarEnabled(false);
        u99Var.setOverScrollMode(2);
        u99Var.setSelectorDrawableColor(0);
        byte b8 = 20;
        u99Var.setItemSelectorColorProvider(new ou9(b8));
        u99Var.setPadding(0, 0, 0, hm.L(48.0f));
        u99Var.setClipToPadding(false);
        byte b9 = 11;
        u99Var.i(new bs1(b9));
        u99Var.setOnItemClickListener(new i99(this) { // from class: aga
            public final /* synthetic */ dha b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // i99
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b10 = b4;
                TLRPC.Dialog dialog2 = null;
                dha dhaVar = this.b;
                switch (b10) {
                    case 0:
                        tr4 tr4Var2 = dhaVar.t2;
                        HashMap hashMap = dhaVar.Q1;
                        zj6 zj6Var = dhaVar.P1;
                        wga wgaVar = dhaVar.F1;
                        bha bhaVar2 = dhaVar.G1;
                        if (bhaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = dhaVar.x2;
                            if (dialog3 != null) {
                                zj6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                dhaVar.X0(2);
                                if (dhaVar.G2 || dhaVar.H2) {
                                    if (((TLRPC.Dialog) wgaVar.e.f(dialog3.id)) == null) {
                                        wgaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = wgaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    wgaVar.f();
                                    dhaVar.v2 = false;
                                    tr4Var2.r.setText("");
                                    dhaVar.E0(false);
                                }
                                for (int i11 = 0; i11 < dhaVar.K0().getChildCount(); i11++) {
                                    View childAt = dhaVar.K0().getChildAt(i11);
                                    if (childAt instanceof hha) {
                                        hha hhaVar = (hha) childAt;
                                        if (hhaVar.getCurrentDialog() == dhaVar.x2.id) {
                                            hhaVar.d(null, false, true);
                                            hhaVar.b(true, true);
                                        }
                                    }
                                }
                                dhaVar.F0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = bhaVar2.E(i10);
                            if (E != null && (dialog = dhaVar.x2) != null) {
                                long j = dialog.id;
                                boolean C2 = ye7.t1(dhaVar.a).C2(j);
                                TLRPC.Dialog dialog4 = dhaVar.x2;
                                zj6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                dhaVar.X0(2);
                                if (dhaVar.G2 || dhaVar.H2) {
                                    if (((TLRPC.Dialog) wgaVar.e.f(dialog4.id)) == null) {
                                        wgaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = wgaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    wgaVar.f();
                                    dhaVar.v2 = false;
                                    tr4Var2.r.setText("");
                                    dhaVar.E0(false);
                                }
                                for (int i12 = 0; i12 < dhaVar.K0().getChildCount(); i12++) {
                                    View childAt2 = dhaVar.K0().getChildAt(i12);
                                    if (childAt2 instanceof hha) {
                                        hha hhaVar2 = (hha) childAt2;
                                        if (hhaVar2.getCurrentDialog() == dhaVar.x2.id) {
                                            hhaVar2.d(E, C2, true);
                                            hhaVar2.b(true, true);
                                        }
                                    }
                                }
                                dhaVar.F0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = dhaVar.F1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                dhaVar.P0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            aha ahaVar = dhaVar.H1;
                            dha dhaVar2 = ahaVar.L;
                            int i14 = ahaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = ahaVar.d.size();
                                    ArrayList arrayList5 = ahaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((sga) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = ahaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            tL_dialog = new TLRPC.TL_dialog();
                                            if (tLObject instanceof TLRPC.User) {
                                                tL_dialog.id = ((TLRPC.User) tLObject).id;
                                            } else if (tLObject instanceof TLRPC.Chat) {
                                                tL_dialog.id = -((TLRPC.Chat) tLObject).id;
                                            }
                                            dialog2 = tL_dialog;
                                        }
                                    }
                                }
                                if (dialog2 == null) {
                                    dhaVar.P0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < dhaVar2.z2.size()) {
                                    TLObject tLObject2 = ((zm3) dhaVar2.z2.get(i16)).a;
                                    tL_dialog = new TLRPC.TL_dialog();
                                    if (tLObject2 instanceof TLRPC.User) {
                                        tL_dialog.id = ((TLRPC.User) tLObject2).id;
                                    } else if (tLObject2 instanceof TLRPC.Chat) {
                                        tL_dialog.id = -((TLRPC.Chat) tLObject2).id;
                                    }
                                    dialog2 = tL_dialog;
                                }
                                if (dialog2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        u99Var.setVisibility(8);
        this.b.addView(u99Var, dve.e(-1, -1, 51));
        ega egaVar3 = new ega(this, context, this.J0, b4);
        this.A1 = egaVar3;
        egaVar3.setSelectorDrawableColor(0);
        egaVar3.setItemSelectorColorProvider(new ou9(b8));
        egaVar3.setPadding(0, 0, 0, hm.L(48.0f));
        egaVar3.setClipToPadding(false);
        getContext();
        m75 m75Var2 = new m75(4);
        this.C1 = m75Var2;
        egaVar3.setLayoutManager(m75Var2);
        this.O2 = new ms0(this, b9);
        m75Var2.O = new fga(this, b4);
        egaVar3.setHorizontalScrollBarEnabled(false);
        egaVar3.setVerticalScrollBarEnabled(false);
        egaVar3.setOverScrollMode(2);
        egaVar3.i(new bs1(b));
        this.b.addView(egaVar3, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        wga wgaVar = new wga(this, context);
        this.F1 = wgaVar;
        egaVar3.setAdapter(wgaVar);
        asb.l(egaVar3, 21, i9, this.J0);
        final byte b10 = 1;
        egaVar3.setOnItemClickListener(new i99(this) { // from class: aga
            public final /* synthetic */ dha b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // i99
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b10;
                TLRPC.Dialog dialog2 = null;
                dha dhaVar = this.b;
                switch (b102) {
                    case 0:
                        tr4 tr4Var2 = dhaVar.t2;
                        HashMap hashMap = dhaVar.Q1;
                        zj6 zj6Var = dhaVar.P1;
                        wga wgaVar2 = dhaVar.F1;
                        bha bhaVar2 = dhaVar.G1;
                        if (bhaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = dhaVar.x2;
                            if (dialog3 != null) {
                                zj6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                dhaVar.X0(2);
                                if (dhaVar.G2 || dhaVar.H2) {
                                    if (((TLRPC.Dialog) wgaVar2.e.f(dialog3.id)) == null) {
                                        wgaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = wgaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    wgaVar2.f();
                                    dhaVar.v2 = false;
                                    tr4Var2.r.setText("");
                                    dhaVar.E0(false);
                                }
                                for (int i11 = 0; i11 < dhaVar.K0().getChildCount(); i11++) {
                                    View childAt = dhaVar.K0().getChildAt(i11);
                                    if (childAt instanceof hha) {
                                        hha hhaVar = (hha) childAt;
                                        if (hhaVar.getCurrentDialog() == dhaVar.x2.id) {
                                            hhaVar.d(null, false, true);
                                            hhaVar.b(true, true);
                                        }
                                    }
                                }
                                dhaVar.F0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = bhaVar2.E(i10);
                            if (E != null && (dialog = dhaVar.x2) != null) {
                                long j = dialog.id;
                                boolean C2 = ye7.t1(dhaVar.a).C2(j);
                                TLRPC.Dialog dialog4 = dhaVar.x2;
                                zj6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                dhaVar.X0(2);
                                if (dhaVar.G2 || dhaVar.H2) {
                                    if (((TLRPC.Dialog) wgaVar2.e.f(dialog4.id)) == null) {
                                        wgaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = wgaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    wgaVar2.f();
                                    dhaVar.v2 = false;
                                    tr4Var2.r.setText("");
                                    dhaVar.E0(false);
                                }
                                for (int i12 = 0; i12 < dhaVar.K0().getChildCount(); i12++) {
                                    View childAt2 = dhaVar.K0().getChildAt(i12);
                                    if (childAt2 instanceof hha) {
                                        hha hhaVar2 = (hha) childAt2;
                                        if (hhaVar2.getCurrentDialog() == dhaVar.x2.id) {
                                            hhaVar2.d(E, C2, true);
                                            hhaVar2.b(true, true);
                                        }
                                    }
                                }
                                dhaVar.F0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = dhaVar.F1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                dhaVar.P0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            aha ahaVar = dhaVar.H1;
                            dha dhaVar2 = ahaVar.L;
                            int i14 = ahaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = ahaVar.d.size();
                                    ArrayList arrayList5 = ahaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((sga) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = ahaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            tL_dialog = new TLRPC.TL_dialog();
                                            if (tLObject instanceof TLRPC.User) {
                                                tL_dialog.id = ((TLRPC.User) tLObject).id;
                                            } else if (tLObject instanceof TLRPC.Chat) {
                                                tL_dialog.id = -((TLRPC.Chat) tLObject).id;
                                            }
                                            dialog2 = tL_dialog;
                                        }
                                    }
                                }
                                if (dialog2 == null) {
                                    dhaVar.P0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < dhaVar2.z2.size()) {
                                    TLObject tLObject2 = ((zm3) dhaVar2.z2.get(i16)).a;
                                    tL_dialog = new TLRPC.TL_dialog();
                                    if (tLObject2 instanceof TLRPC.User) {
                                        tL_dialog.id = ((TLRPC.User) tLObject2).id;
                                    } else if (tLObject2 instanceof TLRPC.Chat) {
                                        tL_dialog.id = -((TLRPC.Chat) tLObject2).id;
                                    }
                                    dialog2 = tL_dialog;
                                }
                                if (dialog2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        egaVar3.setOnScrollListener(new gga(this, b4));
        this.X0.b(egaVar3);
        ega egaVar4 = new ega(this, context, this.J0, b10);
        this.B1 = egaVar4;
        egaVar4.setItemSelectorColorProvider(new ou9(b8));
        egaVar4.setSelectorDrawableColor(0);
        egaVar4.setPadding(0, 0, 0, hm.L(48.0f));
        egaVar4.setClipToPadding(false);
        getContext();
        ve4 ve4Var = new ve4(4, 0, egaVar4);
        this.E1 = ve4Var;
        egaVar4.setLayoutManager(ve4Var);
        byte b11 = 1;
        ve4Var.O = new fga(this, b11);
        egaVar4.setOnItemClickListener(new i99(this) { // from class: aga
            public final /* synthetic */ dha b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // i99
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b3;
                TLRPC.Dialog dialog2 = null;
                dha dhaVar = this.b;
                switch (b102) {
                    case 0:
                        tr4 tr4Var2 = dhaVar.t2;
                        HashMap hashMap = dhaVar.Q1;
                        zj6 zj6Var = dhaVar.P1;
                        wga wgaVar2 = dhaVar.F1;
                        bha bhaVar2 = dhaVar.G1;
                        if (bhaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = dhaVar.x2;
                            if (dialog3 != null) {
                                zj6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                dhaVar.X0(2);
                                if (dhaVar.G2 || dhaVar.H2) {
                                    if (((TLRPC.Dialog) wgaVar2.e.f(dialog3.id)) == null) {
                                        wgaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = wgaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    wgaVar2.f();
                                    dhaVar.v2 = false;
                                    tr4Var2.r.setText("");
                                    dhaVar.E0(false);
                                }
                                for (int i11 = 0; i11 < dhaVar.K0().getChildCount(); i11++) {
                                    View childAt = dhaVar.K0().getChildAt(i11);
                                    if (childAt instanceof hha) {
                                        hha hhaVar = (hha) childAt;
                                        if (hhaVar.getCurrentDialog() == dhaVar.x2.id) {
                                            hhaVar.d(null, false, true);
                                            hhaVar.b(true, true);
                                        }
                                    }
                                }
                                dhaVar.F0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = bhaVar2.E(i10);
                            if (E != null && (dialog = dhaVar.x2) != null) {
                                long j = dialog.id;
                                boolean C2 = ye7.t1(dhaVar.a).C2(j);
                                TLRPC.Dialog dialog4 = dhaVar.x2;
                                zj6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                dhaVar.X0(2);
                                if (dhaVar.G2 || dhaVar.H2) {
                                    if (((TLRPC.Dialog) wgaVar2.e.f(dialog4.id)) == null) {
                                        wgaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = wgaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    wgaVar2.f();
                                    dhaVar.v2 = false;
                                    tr4Var2.r.setText("");
                                    dhaVar.E0(false);
                                }
                                for (int i12 = 0; i12 < dhaVar.K0().getChildCount(); i12++) {
                                    View childAt2 = dhaVar.K0().getChildAt(i12);
                                    if (childAt2 instanceof hha) {
                                        hha hhaVar2 = (hha) childAt2;
                                        if (hhaVar2.getCurrentDialog() == dhaVar.x2.id) {
                                            hhaVar2.d(E, C2, true);
                                            hhaVar2.b(true, true);
                                        }
                                    }
                                }
                                dhaVar.F0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = dhaVar.F1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                dhaVar.P0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            aha ahaVar = dhaVar.H1;
                            dha dhaVar2 = ahaVar.L;
                            int i14 = ahaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = ahaVar.d.size();
                                    ArrayList arrayList5 = ahaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((sga) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = ahaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            tL_dialog = new TLRPC.TL_dialog();
                                            if (tLObject instanceof TLRPC.User) {
                                                tL_dialog.id = ((TLRPC.User) tLObject).id;
                                            } else if (tLObject instanceof TLRPC.Chat) {
                                                tL_dialog.id = -((TLRPC.Chat) tLObject).id;
                                            }
                                            dialog2 = tL_dialog;
                                        }
                                    }
                                }
                                if (dialog2 == null) {
                                    dhaVar.P0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < dhaVar2.z2.size()) {
                                    TLObject tLObject2 = ((zm3) dhaVar2.z2.get(i16)).a;
                                    tL_dialog = new TLRPC.TL_dialog();
                                    if (tLObject2 instanceof TLRPC.User) {
                                        tL_dialog.id = ((TLRPC.User) tLObject2).id;
                                    } else if (tLObject2 instanceof TLRPC.Chat) {
                                        tL_dialog.id = -((TLRPC.Chat) tLObject2).id;
                                    }
                                    dialog2 = tL_dialog;
                                }
                                if (dialog2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        egaVar4.setHasFixedSize(true);
        egaVar4.setItemAnimator(null);
        egaVar4.setHorizontalScrollBarEnabled(false);
        egaVar4.setVerticalScrollBarEnabled(false);
        egaVar4.setOnScrollListener(new gga(this, b11));
        egaVar4.i(new bs1((byte) 13));
        egaVar4.setAdapter(this.H1);
        asb.l(egaVar4, 21, i9, this.J0);
        this.s2 = new x89(egaVar4, true);
        xl4 xl4Var = new xl4(context, this.J0);
        xl4Var.setViewType(12);
        v5b v5bVar = new v5b(context, xl4Var, 1, this.J0);
        this.L1 = v5bVar;
        v5bVar.addView(xl4Var, 0);
        v5bVar.setAnimateLayoutChange(true);
        v5bVar.e(false, false);
        boolean z5 = this.c2;
        osa osaVar = v5bVar.d;
        if (z5) {
            asb.X(osaVar, brb.eh, this.J0);
        }
        osaVar.setText(nd6.M0(2131747866, null));
        egaVar4.setEmptyView(v5bVar);
        egaVar4.setHideIfEmpty(false);
        egaVar4.X1 = true;
        egaVar4.Y1 = false;
        this.b.addView(v5bVar, dve.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(egaVar4, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        fi9 fi9Var = new fi9((byte) 4, context, this);
        this.s1 = fi9Var;
        this.b.addView(fi9Var, dve.e(-1, op7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, hm.e1(), 51);
        layoutParams.topMargin = hm.L((!this.c2 || this.j2[1] == null) ? 58.0f : 111.0f);
        this.N1[0] = new View(context);
        View view = this.N1[0];
        int i10 = brb.V5;
        asb.h(i10, this.J0, view);
        this.N1[0].setAlpha(0.0f);
        this.N1[0].setTag(1);
        this.b.addView(this.N1[0], layoutParams);
        this.b.addView(frameLayout, dve.e(-1, (!this.c2 || this.j2[1] == null) ? 58 : op7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, hm.e1(), 83);
        layoutParams2.bottomMargin = hm.L(48.0f);
        this.N1[1] = new View(context);
        asb.h(i10, this.J0, this.N1[1]);
        this.N1[1].setLayoutParams(layoutParams2);
        if (this.i2 || this.j2[0] != null) {
            f = 4.0f;
            if (this.c2) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.q1 = frameLayout2;
                f2 = 9.0f;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.t1 = frameLayout3;
                frameLayout2.addView(frameLayout3, dve.d(-1, -1.0f, op7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, dve.e(-1, -1, op7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                s1f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new xfa(this, (byte) 4));
                yoa yoaVar = new yoa(context);
                this.u1 = yoaVar;
                yoaVar.setTextSize(15);
                asb.W(yoaVar, brb.Kl, this.J0);
                yoaVar.setEllipsizeByGradient(true);
                W0();
                linearLayout3.addView(yoaVar, dve.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                asb.X(textView, brb.G6, this.J0);
                textView.setText(nd6.M0(2131751700, null).toUpperCase());
                textView.setPadding(hm.L(9.0f), 0, hm.L(9.0f), 0);
                textView.setTypeface(hm.o());
                textView.setGravity(17);
                int i11 = brb.i6;
                hg0 Y = brb.Y(brb.v0(i11, this.J0), 4, 4);
                wrb M = asb.M(i11);
                wqb wqbVar2 = this.J0;
                textView.setBackground(Y);
                egaVar2 = egaVar4;
                asb.j(textView, Y, null, M, wqbVar2);
                linearLayout3.addView(textView, dve.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new xfa(this, (byte) 5));
                s1f.a(textView);
                this.b.addView(frameLayout2, dve.e(-1, 58, 83));
                ArrayList arrayList2 = this.I1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((s67) this.I1.get(0)).k != null && ((s67) this.I1.get(0)).k.forwards > 0) {
                    final s67 s67Var3 = (s67) this.I1.get(0);
                    if (de2.N(ye7.t1(this.a).N0(Long.valueOf(-s67.B0(s67Var3.k)))) && !s67.l3(s67Var3.k)) {
                        final byte b12 = 0;
                        linearLayout = mk9.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: dga
                            public final /* synthetic */ dha b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b13 = b12;
                                s67 s67Var4 = s67Var3;
                                dha dhaVar = this.b;
                                switch (b13) {
                                    case 0:
                                        e eVar = dhaVar.a2;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            dhaVar.dismiss();
                                            eVar.presentFragment(new a97(s67Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = dhaVar.a2;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            dhaVar.dismiss();
                                            eVar2.presentFragment(new a97(s67Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(hm.L(8.0f), hm.L(4.0f), hm.L(8.0f), hm.L(4.0f));
                        hg0 Y2 = brb.Y(brb.v0(i11, this.J0), 6, 6);
                        wrb M2 = asb.M(i11);
                        wqb wqbVar3 = this.J0;
                        linearLayout.setBackground(Y2);
                        asb.j(linearLayout, Y2, null, M2, wqbVar3);
                        s1f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = brb.Ml;
                        asb.s(imageView, i12, this.J0, PorterDuff.Mode.SRC_IN);
                        egaVar = egaVar3;
                        linearLayout.addView(imageView, dve.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        asb.X(textView2, i12, this.J0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(nd6.E(s67Var3.k.forwards, ','));
                        linearLayout.addView(textView2, dve.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, dve.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, dve.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                egaVar = egaVar3;
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, dve.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                egaVar = egaVar3;
                egaVar2 = egaVar4;
                f2 = 9.0f;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.q1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.t1 = frameLayout5;
                frameLayout4.addView(frameLayout5, dve.d(-1, -1.0f, op7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = brb.i6;
                hg0 Y3 = brb.Y(brb.v0(i13, this.J0), 20, 20);
                wrb M3 = asb.M(i13);
                wqb wqbVar4 = this.J0;
                textView3.setBackground(Y3);
                asb.j(textView3, Y3, null, M3, wqbVar4);
                asb.X(textView3, this.c2 ? brb.gh : brb.n5, this.J0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
                textView3.setTypeface(hm.o());
                textView3.setGravity(17);
                if (!this.c2 || this.j2[1] == null) {
                    textView3.setText(nd6.M0(2131751695, null).toUpperCase());
                } else {
                    textView3.setText(nd6.M0(2131743007, null).toUpperCase());
                }
                textView3.setOnClickListener(new xfa(this, (byte) 6));
                frameLayout5.addView(textView3, dve.e(-1, -1, op7.D1));
                this.b.addView(frameLayout4, dve.e(-1, 58, 87));
                ArrayList arrayList3 = this.I1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((s67) this.I1.get(0)).k != null && ((s67) this.I1.get(0)).k.forwards > 0) {
                    final s67 s67Var4 = (s67) this.I1.get(0);
                    if (de2.N(ye7.t1(this.a).N0(Long.valueOf(-s67.B0(s67Var4.k)))) && !s67.l3(s67Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.x1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        hg0 Y4 = brb.Y(brb.v0(this.c2 ? brb.Vg : i13, this.J0), 20, 20);
                        wrb M4 = asb.M(this.c2 ? brb.Vg : i13);
                        wqb wqbVar5 = this.J0;
                        linearLayout4.setBackground(Y4);
                        asb.j(linearLayout4, Y4, null, M4, wqbVar5);
                        frameLayout5.addView(linearLayout4, dve.e(-2, -1, 21));
                        final byte b13 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: dga
                            public final /* synthetic */ dha b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b132 = b13;
                                s67 s67Var42 = s67Var4;
                                dha dhaVar = this.b;
                                switch (b132) {
                                    case 0:
                                        e eVar = dhaVar.a2;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            dhaVar.dismiss();
                                            eVar.presentFragment(new a97(s67Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = dhaVar.a2;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            dhaVar.dismiss();
                                            eVar2.presentFragment(new a97(s67Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        asb.s(imageView2, this.c2 ? brb.gh : brb.n5, this.J0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, dve.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(s67Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        asb.X(textView4, this.c2 ? brb.gh : brb.n5, this.J0);
                        textView4.setGravity(16);
                        textView4.setTypeface(hm.o());
                        linearLayout4.addView(textView4, dve.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.N1[1].setAlpha(0.0f);
            egaVar = egaVar3;
            egaVar2 = egaVar4;
            f = 4.0f;
            f2 = 9.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.v1 = frameLayout6;
        this.b.addView(frameLayout6, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.t1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w1 = frameLayout7;
        this.b.addView(frameLayout7, dve.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        hga hgaVar = new hga(this, context, (byte) 0);
        this.m1 = hgaVar;
        hgaVar.setWillNotDraw(false);
        hgaVar.setAlpha(0.0f);
        hgaVar.setVisibility(4);
        this.b.addView(hgaVar, dve.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        hgaVar.setOnTouchListener(new a12((byte) 24));
        dy0 dy0Var = this.c;
        boolean z6 = hm.B(brb.v0(brb.h5, this.J0)) > 0.721f;
        this.S2 = z6;
        hm.j3(dy0Var, z6);
        iga igaVar = new iga(this, context, pgaVar, this.J0);
        this.n1 = igaVar;
        igaVar.K = true;
        if (this.c2) {
            gv3 editText = igaVar.getEditText();
            int i14 = brb.eh;
            editText.setTextColor(brb.v0(i14, this.J0));
            igaVar.getEditText().setCursorColor(brb.v0(i14, this.J0));
        }
        igaVar.setHint(nd6.M0(2131745158, null));
        igaVar.s();
        igaVar.setPadding(0, 0, hm.L(84.0f), 0);
        hgaVar.addView(igaVar, dve.e(-1, -2, 51));
        hgaVar.setClipChildren(false);
        hgaVar.setClipToPadding(false);
        igaVar.setClipChildren(false);
        igaVar.getEditText().addTextChangedListener(new jga(this, (byte) 0));
        hga hgaVar2 = new hga(this, context, (byte) 1);
        this.p1 = hgaVar2;
        hgaVar2.setFocusable(true);
        hgaVar2.setFocusableInTouchMode(true);
        hgaVar2.setVisibility(4);
        hgaVar2.setScaleX(0.2f);
        hgaVar2.setScaleY(0.2f);
        hgaVar2.setAlpha(0.0f);
        this.b.addView(hgaVar2, dve.e(op7.u1, 50, 85));
        kj3 kj3Var = new kj3(this, context, this.J0);
        this.o1 = kj3Var;
        int L3 = hm.L(52.0f);
        int L4 = hm.L(38.0f);
        kj3Var.L = L3;
        kj3Var.M = L4;
        float L5 = hm.L(1.0f);
        float L6 = hm.L(6.0f);
        kj3Var.P = L5;
        kj3Var.Q = L6;
        kj3Var.t0 = true;
        hgaVar2.addView(kj3Var, dve.g());
        kj3Var.setOnClickListener(new xfa(this, (byte) 0));
        kj3Var.setOnLongClickListener(new zt(this, (byte) 16));
        this.e2.setTextSize(hm.L(12.0f));
        this.e2.setTypeface(hm.o());
        if (num != null) {
            this.W1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.X1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.Y1 = linearLayout5;
            linearLayout5.setPadding(hm.L(12.0f), hm.L(f), hm.L(12.0f), hm.L(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = brb.i6;
            asb.R(linearLayout5, brb.Y(T(i15), 6, 6), null, asb.M(i15), this.J0);
            vh2 vh2Var = new vh2(24, this.J0, context);
            this.Z1 = vh2Var;
            vh2Var.b(brb.h7, brb.j7, brb.k7);
            vh2Var.setDrawUnchecked(true);
            vh2Var.a(false, false);
            vh2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(vh2Var, dve.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            asb.X(textView5, i8, this.J0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(nd6.Z(2131743201, hm.g0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, dve.t(-2, -2, 16, 9, 0, 0, 0));
            s1f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new xfa(this, (byte) 1));
            frameLayout8.addView(linearLayout5, dve.e(-2, -2, 17));
            if (this.q1 == null) {
                View view2 = new View(context);
                asb.h(brb.d7, this.J0, view2);
                frameLayout8.addView(view2, dve.a(-1.0f, this.c2 ? 0.66f : 1.0f / hm.p, 55));
            }
            this.b.addView(frameLayout8, dve.e(-1, 58, 83));
            if (this.q1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        rm0 rm0Var = new rm0(this.N2.b(fi9Var, null));
        this.Q2 = rm0Var;
        if (rha.f()) {
            ga6.e(262144);
        }
        rm0Var.b(hm.L(72.0f), true);
        jm0 b14 = this.M2.b(this.y2, swd.f(this.J0));
        this.P2 = b14;
        b14.U = true;
        b14.t(hm.L(29.0f), hm.L(29.0f), 0.0f, 0.0f);
        b14.v(hm.L(32.0f));
        b14.S.g = 0.4f;
        b14.o();
        jm0 b15 = this.L2.b(hgaVar, swd.f(this.J0));
        this.R2 = b15;
        b15.s(hm.L(22.0f));
        b15.r(hm.L(f2));
        hgaVar.setPadding(hm.L(f2), hm.L(7.0f), hm.L(f2), hm.L(7.0f));
        FrameLayout frameLayout9 = this.t1;
        if (frameLayout9 != null) {
            jm0 b16 = this.L2.b(frameLayout9, swd.f(this.J0));
            b16.r(hm.L(f2));
            b16.s(hm.L(22.0f));
            this.t1.setBackground(b16);
            this.t1.setPadding(hm.L(f2), hm.L(f2), hm.L(f2), hm.L(f2));
        }
        FrameLayout frameLayout10 = this.X1;
        if (frameLayout10 != null) {
            jm0 b17 = this.L2.b(frameLayout10, swd.f(this.J0));
            b17.r(hm.L(f2));
            b17.s(hm.L(22.0f));
            this.X1.setBackground(b17);
            this.X1.setPadding(hm.L(f2), hm.L(f2), hm.L(f2), hm.L(f2));
        }
        X0(0);
        bl3.x4(k5.a(this.a));
        if (wgaVar.d.isEmpty()) {
            op7.f(this.a).b(this, op7.r);
        }
        int i16 = this.a;
        byte b18 = 0;
        nh7.a0(i16).a.c(new bu(i16, (int) b18, (Object) new kga(this), (byte) 6));
        iu6.d0(this.a).P0(true);
        this.X0.i(this.b);
        o05 o05Var2 = this.X0;
        o05Var2.a = new yfa(this, b18);
        o05Var2.d = new z05(hm.L(48.0f));
        hm.Q3(1.0f, egaVar, true, false);
        hm.Q3(1.0f, egaVar2, false, false);
        dy0 dy0Var2 = this.c;
        yfa yfaVar = new yfa(this, (byte) 1);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(dy0Var2, yfaVar);
    }

    public static dha H0(Context context, s67 s67Var, String str, boolean z, String str2) {
        return new dha(context, s67Var != null ? te4.t(s67Var) : null, str, null, z, str2, null, false);
    }

    public static void R0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, wqb wqbVar) {
        int v0 = brb.v0(i, wqbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            asb.R(childAt, brb.Y(v0, i4, i3), null, asb.M(i), wqbVar);
            i2++;
        }
    }

    @Override // my0
    public final boolean D() {
        return false;
    }

    public final void E0(boolean z) {
        tr4 tr4Var = this.t2;
        l7 l7Var = tr4Var.r;
        l7 l7Var2 = tr4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        ega egaVar = this.A1;
        ega egaVar2 = this.B1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && l7Var2.hasFocus()) || this.H2)) {
            this.v2 = true;
            if (this.x2 == null) {
                hm.T3(egaVar, false, 0.98f, true, true);
                hm.R3(egaVar2, true);
            }
        } else {
            if (this.x2 == null) {
                hm.T3(egaVar, true, 0.98f, true, true);
                hm.R3(egaVar2, false);
            }
            z2 = false;
        }
        if (this.G2 != z2 || z) {
            this.G2 = z2;
            aha ahaVar = this.H1;
            ahaVar.f();
            this.F1.f();
            boolean z3 = this.G2;
            int i = this.F2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((v66) egaVar2.getLayoutManager()).g1(0, -egaVar2.getPaddingTop());
                } else {
                    ((v66) egaVar2.getLayoutManager()).g1(0, this.F2 - egaVar2.getPaddingTop());
                }
                ahaVar.E(l7Var2.getText().toString());
                return;
            }
            m75 m75Var = this.C1;
            if (i == Integer.MAX_VALUE) {
                m75Var.g1(0, 0);
            } else {
                m75Var.g1(0, 0);
            }
        }
    }

    public final void F0() {
        TLRPC.Dialog dialog = this.x2;
        if (dialog != null) {
            View view = null;
            this.x2 = null;
            byte b = 0;
            for (int i = 0; i < K0().getChildCount(); i++) {
                View childAt = K0().getChildAt(i);
                if ((childAt instanceof hha) && ((hha) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            qsa qsaVar = this.w2;
            if (qsaVar != null) {
                qsaVar.d();
            }
            K0().setVisibility(0);
            tr4 tr4Var = this.t2;
            tr4Var.setVisibility(0);
            l7 l7Var = tr4Var.r;
            if (this.G2 || this.H2) {
                this.y2.I.v = true;
                l7Var.requestFocus();
                hm.E3(l7Var);
            }
            int[] iArr = new int[2];
            qsa qsaVar2 = new qsa(new bm4(1000.0f));
            rsa rsaVar = new rsa(0.0f);
            zv1 zv1Var = this.a2;
            rsaVar.b((zv1Var == null || !zv1Var.b) ? 800.0f : 10.0f);
            rsaVar.a(1.0f);
            qsaVar2.m = rsaVar;
            this.w2 = qsaVar2;
            qsaVar2.b(new wfa(this, (hha) view, iArr, b));
            this.w2.a(new hx0(this, (byte) 10));
            this.w2.h();
        }
    }

    public final void G0() {
        boolean z = false;
        if (this.f2 == null && this.j2[0] == null) {
            return;
        }
        try {
            ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", J0()));
            tga tgaVar = this.n2;
            if ((tgaVar == null || !tgaVar.B()) && (this.b2 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.f2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.b2).H0(new n74((byte) 7, z));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // my0
    public void H() {
        super.H();
        iga igaVar = this.n1;
        if (igaVar != null) {
            igaVar.o();
        }
    }

    public final int I0() {
        ega egaVar = this.A1;
        if (egaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = egaVar.getChildAt(0);
        e99 e99Var = (e99) egaVar.H(childAt);
        if (e99Var == null) {
            return -1000;
        }
        int paddingTop = egaVar.getPaddingTop();
        if (e99Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String J0() {
        String str;
        String[] strArr = this.j2;
        rga rgaVar = this.R1;
        if (rgaVar != null) {
            str = strArr[rgaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.f2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        vh2 vh2Var = this.Z1;
        if (vh2Var != null && vh2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", hm.n0(this.W1)).build().toString();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final u99 K0() {
        return (this.G2 || this.H2) ? this.B1 : this.A1;
    }

    public final void L0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        u99 u99Var = this.z1;
        u99Var.setPivotX(width);
        u99Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        u99Var.setScaleX(f3);
        u99Var.setScaleY(f3);
        u99Var.setAlpha(f);
        u99 K0 = K0();
        K0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        K0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        K0.setScaleX(f4);
        K0.setScaleY(f4);
        float f5 = 1.0f - f;
        K0.setAlpha(f5);
        tr4 tr4Var = this.t2;
        tr4Var.setPivotX(tr4Var.getWidth() / 2.0f);
        tr4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        tr4Var.setScaleX(f6);
        tr4Var.setScaleY(f6);
        tr4Var.setAlpha(f5);
        a aVar = this.u2;
        aVar.getBackButton().setTranslationX((-hm.L(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(hm.L(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(hm.L(16.0f) * f5);
        aVar.setAlpha(f);
        u99Var.getLocationInWindow(iArr);
        float interpolation = r53.g.getInterpolation(f);
        for (int i = 0; i < K0.getChildCount(); i++) {
            View childAt = K0.getChildAt(i);
            if (childAt instanceof hha) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < u99Var.getChildCount(); i2++) {
            View childAt2 = u99Var.getChildAt(i2);
            if (childAt2 instanceof nha) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((u99Var.getTranslationY() + childAt2.getY()) - view.getY()))));
            }
        }
        this.b.requestLayout();
        K0.invalidate();
    }

    public final void O0(boolean z) {
        byte b = 0;
        View[] viewArr = this.N1;
        if (z) {
            if (viewArr[0].getTag() == null) {
                return;
            }
        } else if (viewArr[0].getTag() != null) {
            return;
        }
        viewArr[0].setTag(z ? null : 1);
        if (z) {
            viewArr[0].setVisibility(0);
        }
        AnimatorSet[] animatorSetArr = this.O1;
        AnimatorSet animatorSet = animatorSetArr[0];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[0] = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(viewArr[0], (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        animatorSetArr[0].setDuration(150L);
        animatorSetArr[0].addListener(new nga(this, z, b));
        animatorSetArr[0].start();
    }

    @Override // my0
    public final int P() {
        return this.b.getMeasuredHeight() - this.S1;
    }

    public final void P0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        zga zgaVar;
        if (dialog instanceof vga) {
            N0(view);
            return;
        }
        if (((view instanceof hha) && ((hha) view).G) || ((view instanceof rx8) && ((rx8) view).p0)) {
            T0(dialog.id, view);
            return;
        }
        u99 u99Var = this.z1;
        if (u99Var.getVisibility() != 8 || (activity = this.b2) == null) {
            return;
        }
        boolean y = fh3.y(dialog.id);
        byte b = this.K1;
        if (y) {
            TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(-dialog.id));
            if (de2.T(N0) && !N0.megagroup) {
                TLRPC.Chat N02 = ye7.t1(this.a).N0(Long.valueOf(-dialog.id));
                if ((!de2.n(N02) && !N02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = nd6.M0(2131745292, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    if (b == 3) {
                        if (de2.P(10, N0)) {
                            ieVar.U = nd6.M0(2131751017, null);
                        } else {
                            ieVar.U = nd6.M0(2131751018, null);
                        }
                    } else if (b != 2) {
                        ieVar.U = nd6.M0(2131752382, null);
                    } else if (this.i2) {
                        ieVar.U = nd6.M0(2131746282, null);
                    } else if (de2.P(10, N0)) {
                        ieVar.U = nd6.M0(2131751025, null);
                    } else {
                        ieVar.U = nd6.M0(2131751026, null);
                    }
                    um8.y(null, 2131747526, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (fh3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M02 = nd6.M0(2131745292, null);
            ie ieVar2 = alertDialog$Builder2.a;
            ieVar2.S = M02;
            if (b == 3) {
                ieVar2.U = nd6.M0(2131743711, null);
            } else if (b != 0) {
                ieVar2.U = nd6.M0(2131746871, null);
            } else {
                ieVar2.U = nd6.M0(2131748826, null);
            }
            um8.y(null, 2131747526, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        zj6 zj6Var = this.P1;
        if (zj6Var.h(j) >= 0) {
            zj6Var.l(dialog.id);
            this.Q1.remove(dialog);
            if (view instanceof rx8) {
                ((rx8) view).y(false, true);
            } else if (view instanceof hha) {
                ((hha) view).b(false, true);
            }
            X0(1);
        } else {
            TLRPC.User Y1 = ye7.t1(this.a).Y1(Long.valueOf(dialog.id));
            TLRPC.Chat N03 = ye7.t1(this.a).N0(Long.valueOf(-dialog.id));
            if ((nec.w(Y1) && (((l = ye7.t1(this.a).h4.l(-Y1.id)) != null && !l.isEmpty()) || !ye7.t1(this.a).h4.e(-Y1.id))) || (fh3.y(dialog.id) && (de2.c0(N03) || (de2.p0(N03) && de2.A(this.a, N03, 24))))) {
                this.x2 = dialog;
                this.D1.g1(0, this.k2 - u99Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                lga lgaVar = new lga(this, dialog, atomicReference, view);
                atomicReference.set(new as8((Object) this, (Object) atomicReference, (Object) lgaVar, (Object) dialog, (byte) 24));
                op7 f = op7.f(this.a);
                int i = op7.t5;
                f.a(lgaVar, i);
                ArrayList l2 = ye7.t1(this.a).h4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    lgaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    ye7.t1(i2).h4.o(-dialog.id);
                    hm.d3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            zj6Var.k(dialog.id, dialog);
            if (view instanceof rx8) {
                ((rx8) view).y(true, true);
            } else if (view instanceof hha) {
                ((hha) view).b(true, true);
            }
            X0(2);
            long j2 = aec.h(this.a).n;
            if (this.G2) {
                wga wgaVar = this.F1;
                zj6 zj6Var2 = wgaVar.e;
                ArrayList arrayList = wgaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) zj6Var2.f(dialog.id);
                if (dialog2 == null) {
                    wgaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                wgaVar.f();
                this.v2 = false;
                tr4 tr4Var = this.t2;
                tr4Var.r.setText("");
                E0(false);
                hm.t1(tr4Var.r);
            }
        }
        aha ahaVar = this.H1;
        if (ahaVar == null || (zgaVar = ahaVar.I) == null) {
            return;
        }
        zgaVar.l(0, zgaVar.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    public final void Q0(final boolean z) {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            zj6 zj6Var = this.P1;
            int m = zj6Var.m();
            hga hgaVar = this.m1;
            iga igaVar = this.n1;
            if (i3 >= m) {
                Editable text = igaVar.getText();
                lv3 lv3Var = igaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = iu6.d0(this.a).Y(charSequenceArr, true, true);
                vh2 vh2Var = this.Z1;
                int i4 = (vh2Var == null || !vh2Var.a.q) ? -1 : this.W1;
                ArrayList arrayList = new ArrayList();
                if (this.I1 != null) {
                    i = 0;
                    while (i2 < zj6Var.m()) {
                        long j = zj6Var.j(i2);
                        long N1 = ye7.t1(this.a).N1(j);
                        if (N1 <= 0) {
                            N1 = fh3.j(ye7.t1(this.a).Q2(j));
                        }
                        if (hgaVar.getTag() != null && lv3Var.length() > 0 && N1 > 0) {
                            i++;
                        }
                        if (N1 > 0) {
                            i++;
                        }
                        if (N1 > 0 && !arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                        }
                        i2++;
                    }
                } else {
                    rga rgaVar = this.R1;
                    ?? r9 = rgaVar != null ? rgaVar.e : 0;
                    if (this.A2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < zj6Var.m()) {
                            long j2 = zj6Var.j(i5);
                            long N12 = ye7.t1(this.a).N1(j2);
                            if (N12 <= 0) {
                                N12 = fh3.j(ye7.t1(this.a).Q2(j2));
                            }
                            int i7 = i2;
                            if (this.A2 != null && hgaVar.getTag() != null && lv3Var.length() > 0 && charSequenceArr[i7] != null && N12 > 0) {
                                i6++;
                            }
                            if (N12 > 0) {
                                i6++;
                            }
                            if (N12 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                                arrayList.add(Long.valueOf(j2));
                            }
                            i5++;
                            i2 = i7;
                        }
                        i = i6;
                    } else {
                        int i8 = 0;
                        if (this.J1[r9] != null) {
                            for (int i9 = 0; i9 < zj6Var.m(); i9++) {
                                long j3 = zj6Var.j(i9);
                                long N13 = ye7.t1(this.a).N1(j3);
                                if (N13 <= 0) {
                                    N13 = fh3.j(ye7.t1(this.a).Q2(j3));
                                }
                                if (hgaVar.getTag() != null && lv3Var.length() > 0 && N13 > 0) {
                                    i8++;
                                }
                                if (N13 > 0) {
                                    i8++;
                                }
                                if (N13 > 0 && !arrayList.contains(Long.valueOf(j3))) {
                                    arrayList.add(Long.valueOf(j3));
                                }
                            }
                        }
                        i = i8;
                    }
                }
                final int i10 = i4;
                jk.Z(this.a, arrayList, i, new rfc() { // from class: cga
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [wqb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // rfc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        s67 s67Var;
                        iga igaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        s67 s67Var2;
                        haa b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        s67 s67Var3;
                        s67 s67Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        dha dhaVar = dha.this;
                        String[] strArr2 = dhaVar.J1;
                        hga hgaVar2 = dhaVar.m1;
                        iga igaVar3 = dhaVar.n1;
                        HashMap hashMap3 = dhaVar.Q1;
                        Long l3 = 0L;
                        zj6 zj6Var2 = dhaVar.P1;
                        ArrayList arrayList4 = dhaVar.I1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= zj6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = zj6Var2.j(i15);
                                boolean C2 = ye7.t1(dhaVar.a).C2(j7);
                                hga hgaVar3 = hgaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(zj6Var2.f(j7));
                                if (tL_forumTopic2 == null || !C2) {
                                    i14 = i15;
                                    z5 = C2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = C2;
                                    j6 = fh3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    s67Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    s67Var3 = new s67(dhaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (s67Var3 != null) {
                                    s67Var3.p = true;
                                }
                                if (hgaVar3.getTag() == null || igaVar3.a.length() <= 0) {
                                    s67Var4 = s67Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    s67Var4 = s67Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    haa b2 = haa.b(charSequence == null ? null : charSequence.toString(), j7, s67Var4, s67Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.Q = l5 == null ? 0L : l5.longValue();
                                    b2.R = j6;
                                    jaa.B(dhaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = jaa.B(dhaVar.a).p0(dhaVar.I1, j7, !dhaVar.D2, false, z10, 0, 0, s67Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (zj6Var2.m() == 1) {
                                    jk.q0(p0, r11, dhaVar.a2);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                hgaVar2 = hgaVar3;
                                z7 = z9;
                                l3 = l2;
                                arrayList4 = arrayList2;
                                charSequenceArr3 = charSequenceArr2;
                            }
                            int size = arrayList6.size();
                            int i16 = 0;
                            while (i16 < size) {
                                Object obj2 = arrayList6.get(i16);
                                i16++;
                                long longValue2 = ((Long) obj2).longValue();
                                TLRPC.Dialog dialog = (TLRPC.Dialog) zj6Var2.f(longValue2);
                                zj6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!zj6Var2.i()) {
                                dhaVar.M0(zj6Var2, arrayList2.size(), zj6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(zj6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            rga rgaVar2 = dhaVar.R1;
                            ?? r12 = rgaVar2 != null ? rgaVar2.e : 0;
                            if (dhaVar.A2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < zj6Var2.m()) {
                                    long j8 = zj6Var2.j(i17);
                                    boolean C22 = ye7.t1(dhaVar.a).C2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(zj6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !C22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = fh3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || C22) {
                                        i13 = i17;
                                        l = l6;
                                        s67Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        s67Var2 = new s67(dhaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (dhaVar.A2 != null) {
                                        if (hgaVar2.getTag() != null && igaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            s67 s67Var5 = s67Var2;
                                            s67Var2 = s67Var5;
                                            jaa.B(dhaVar.a).q0(haa.b(charSequenceArr3[0].toString(), j8, null, s67Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = haa.b(null, j8, s67Var2, s67Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = dhaVar.A2;
                                    } else if (hgaVar2.getTag() == null || igaVar3.a.length() <= 0) {
                                        b = haa.b(strArr[r12], j8, s67Var2, s67Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = haa.b(charSequence2 == null ? null : charSequence2.toString(), j8, s67Var2, s67Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.Q = l == null ? 0L : l.longValue();
                                    b.R = j5;
                                    jaa.B(dhaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < zj6Var2.m()) {
                                    long j9 = zj6Var2.j(i18);
                                    boolean C23 = ye7.t1(dhaVar.a).C2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(zj6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !C23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = fh3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || C23) {
                                        z3 = z14;
                                        c = 0;
                                        s67Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        s67Var = new s67(dhaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (hgaVar2.getTag() == null || igaVar3.a.length() <= 0) {
                                        igaVar2 = igaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        haa b3 = haa.b(charSequence3 == null ? null : charSequence3.toString(), j9, s67Var, s67Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            igaVar2 = igaVar3;
                                            longValue = 0;
                                        } else {
                                            igaVar2 = igaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.Q = longValue;
                                        b3.R = j4;
                                        jaa.B(dhaVar.a).q0(b3);
                                    }
                                    s67 s67Var6 = s67Var;
                                    haa b4 = haa.b(strArr2[r12], j9, s67Var6, s67Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.Q = l7 == null ? 0L : l7.longValue();
                                    b4.R = j4;
                                    jaa.B(dhaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    igaVar3 = igaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                dhaVar.M0(zj6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(zj6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            dhaVar.M0(zj6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(zj6Var2.n(i11)), !z2);
                        }
                        tga tgaVar = dhaVar.n2;
                        if (tgaVar != null) {
                            tgaVar.u();
                        }
                        dhaVar.dismiss();
                    }
                });
                return;
            }
            if (jk.h(getContext(), this.a, zj6Var.j(i3), hgaVar.getTag() != null && igaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void S0(boolean z) {
        hga hgaVar = this.m1;
        byte b = 1;
        if (z == (hgaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        hgaVar.setTag(z ? 1 : null);
        iga igaVar = this.n1;
        if (igaVar.getEditText().isFocused()) {
            hm.t1(igaVar.getEditText());
        }
        igaVar.k(true);
        FrameLayout frameLayout = this.X1;
        hga hgaVar2 = this.p1;
        FrameLayout frameLayout2 = this.q1;
        if (z) {
            hgaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            hgaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = lkc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.x1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = lkc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.y1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(hgaVar, (Property<hga, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(hgaVar2, (Property<hga, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(hgaVar2, (Property<hga, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(hgaVar2, (Property<hga, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.N1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.t1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.c2 && z) {
                f = hm.L(this.Y1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.y1.playTogether(arrayList);
        this.y1.setInterpolator(new DecelerateInterpolator());
        this.y1.setDuration(180L);
        this.y1.addListener(new nga(this, z, b));
        this.y1.start();
    }

    public final void T0(long j, View view) {
        int i = -this.C2;
        this.C2 = i;
        hm.A3(i, view, null);
        xx0.E.a();
        String r = j >= 0 ? nec.r(ye7.t1(this.a).Y1(Long.valueOf(j))) : "";
        boolean N3 = ye7.t1(this.a).N3();
        wqb wqbVar = this.J0;
        byte b = 1;
        FrameLayout frameLayout = this.v1;
        (N3 ? new d41(frameLayout, wqbVar).Q(R.raw.star_premium_2, 36, hm.S2(nd6.a0(null, null, 2131743383, r))) : new d41(frameLayout, wqbVar).K(R.raw.star_premium_2, hm.S2(nd6.a0(null, null, 2131743383, r)), nd6.M0(2131743382, null), new zfa(this, b))).j();
    }

    public final void U0() {
        hb hbVar;
        hga hgaVar = this.m1;
        if (hgaVar == null) {
            return;
        }
        iga igaVar = this.n1;
        if (igaVar == null || !igaVar.m()) {
            pga pgaVar = this.y2;
            if (pgaVar != null && (hbVar = pgaVar.I) != null && !hbVar.f) {
                Typeface typeface = hm.a;
            }
        } else {
            igaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.X1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + hm.L(48.0f);
        }
        FrameLayout frameLayout2 = this.q1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        hgaVar.setTranslationY(f2);
        this.p1.setTranslationY(f2);
    }

    public final void V0() {
        if (this.m2) {
            return;
        }
        boolean z = this.G2;
        ega egaVar = this.A1;
        ega egaVar2 = this.B1;
        ega egaVar3 = z ? egaVar2 : egaVar;
        if (egaVar3.getChildCount() > 0) {
            View childAt = egaVar3.getChildAt(0);
            for (int i = 0; i < egaVar3.getChildCount(); i++) {
                if (egaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = egaVar3.getChildAt(i);
                }
            }
            e99 e99Var = (e99) egaVar3.H(childAt);
            int top = childAt.getTop() - hm.L(8.0f);
            int i2 = (top <= 0 || e99Var == null || e99Var.b() != 0) ? 0 : top;
            if (top < 0 || e99Var == null || e99Var.b() != 0) {
                this.F2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                O0(true);
                top = i2;
            } else {
                this.F2 = childAt.getTop();
                O0(false);
            }
            u99 u99Var = this.z1;
            if (u99Var.getVisibility() == 0) {
                if (u99Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = u99Var.getChildAt(0);
                for (int i3 = 0; i3 < u99Var.getChildCount(); i3++) {
                    if (u99Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = u99Var.getChildAt(i3);
                    }
                }
                e99 e99Var2 = (e99) u99Var.H(childAt2);
                int top2 = childAt2.getTop() - hm.L(8.0f);
                int i4 = (top2 <= 0 || e99Var2 == null || e99Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || e99Var2 == null || e99Var2.b() != 0) {
                    this.F2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    O0(true);
                    top2 = i4;
                } else {
                    this.F2 = childAt2.getTop();
                    O0(false);
                }
                top = hm.U1(u99Var.getAlpha(), top, top2);
            }
            int i5 = this.k2;
            if (i5 != top) {
                this.l2 = i5;
                float f = top;
                int i6 = (int) (this.o2 + f);
                this.k2 = i6;
                egaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.o2 + f);
                this.k2 = i7;
                egaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.o2);
                this.k2 = i8;
                u99Var.setTopGlowOffset(i8);
                this.l1.setTranslationY(this.k2 + this.o2);
                this.L1.setTranslationY(this.k2 + this.o2);
                this.b.invalidate();
            }
        }
    }

    public final void W0() {
        yoa yoaVar = this.u1;
        if (yoaVar != null) {
            String J0 = J0();
            if (J0.startsWith("https://")) {
                J0 = J0.substring(8);
            } else if (J0.startsWith("http://")) {
                J0 = J0.substring(7);
            }
            yoaVar.l(J0, false);
        }
    }

    public final void X0(int i) {
        zj6 zj6Var = this.P1;
        if (zj6Var.m() == 0) {
            S0(false);
            return;
        }
        ArrayList arrayList = this.I1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.m1.getTag();
        iga igaVar = this.n1;
        if (tag != null && igaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < zj6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) zj6Var.n(i2)).id;
            long N1 = ye7.t1(this.a).N1(j2);
            if (N1 <= 0) {
                N1 = fh3.j(ye7.t1(this.a).Q2(j2));
            }
            j += N1;
        }
        int max = Math.max(1, zj6Var.m());
        boolean z = i != 0;
        kj3 kj3Var = this.o1;
        kj3Var.g(max, z);
        kj3Var.i(size, j, i != 0);
        S0(true);
        igaVar.setPadding(0, 0, Math.max(hm.L(84.0f), kj3Var.l()), 0);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.r;
        if (i == i3) {
            wga wgaVar = this.F1;
            if (wgaVar != null) {
                wgaVar.E();
            }
            op7.f(this.a).n(this, i3);
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        iga igaVar = this.n1;
        if (igaVar != null) {
            hm.t1(igaVar.getEditText());
        }
        this.T1 = false;
        super.dismiss();
        op7.f(this.a).n(this, op7.r);
    }

    @Override // my0, android.app.Dialog
    public final void onBackPressed() {
        if (this.x2 != null) {
            F0();
            return;
        }
        iga igaVar = this.n1;
        if (igaVar == null || !igaVar.e) {
            super.onBackPressed();
        } else {
            igaVar.k(true);
        }
    }

    @Override // my0
    public final void q0() {
        try {
            super.q0();
            h15 h15Var = this.K2;
            if (h15Var != null) {
                h15Var.a(brb.v0(brb.d6, this.J0));
            }
            dy0 dy0Var = this.c;
            if (dy0Var != null) {
                boolean z = hm.B(brb.v0(brb.h5, this.J0)) > 0.721f;
                if (z != this.S2) {
                    this.S2 = z;
                    hm.j3(dy0Var, z);
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public void N0(View view) {
    }

    public void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public dha(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public dha(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, wqb wqbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, wqbVar);
    }
}
