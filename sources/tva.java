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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class tva extends jz0 implements r18 {
    public static final /* synthetic */ int S2 = 0;
    public final uua A1;
    public u16 A2;
    public final tg5 B1;
    public int B2;
    public final tg5 C1;
    public boolean C2;
    public final hl4 D1;
    public o8 D2;
    public final mva E1;
    public int E2;
    public final rva F1;
    public boolean F2;
    public final qva G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final jw3 I2;
    public final byte J1;
    public final y95 J2;
    public final rkb K1;
    public final jn0 K2;
    public final Drawable L1;
    public final jn0 L2;
    public final View[] M1;
    public final jn0 M2;
    public final AnimatorSet[] N1;
    public final uc0 N2;
    public final cu6 O1;
    public final hn0 O2;
    public final HashMap P1;
    public final rn0 P2;
    public final hva Q1;
    public final hn0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final ck2 Y1;
    public final zw1 Z1;
    public final Activity a2;
    public final boolean b2;
    public boolean c2;
    public final TextPaint d2;
    public TLRPC.TL_exportedMessageLink e2;
    public boolean f2;
    public boolean g2;
    public final boolean h2;
    public final String[] i2;
    public int j2;
    public final FrameLayout k1;
    public int k2;
    public final xua l1;
    public boolean l2;
    public final yua m1;
    public jva m2;
    public final ln3 n1;
    public float n2;
    public final xua o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final l69 r1;
    public final fm9 r2;
    public final FrameLayout s1;
    public final ky4 s2;
    public final t3b t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public j7b v2;
    public final LinearLayout w1;
    public TLRPC.Dialog w2;
    public AnimatorSet x1;
    public final fva x2;
    public final bn9 y1;
    public ArrayList y2;
    public final uua z1;
    public TL_stories.StoryItem z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tva(Context context, zw1 zw1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, f6c f6cVar) {
        super(1, f6cVar, context, true);
        byte b;
        int i;
        float f;
        uua uuaVar;
        float f2;
        int i2;
        LinearLayout linearLayout;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.I1 = strArr;
        this.M1 = new View[2];
        this.N1 = new AnimatorSet[2];
        this.O1 = new cu6();
        this.P1 = new HashMap();
        this.R1 = -1;
        final byte b4 = 0;
        this.S1 = false;
        new Paint(1);
        this.d2 = new TextPaint(1);
        String[] strArr2 = new String[2];
        this.i2 = strArr2;
        this.y2 = new ArrayList();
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
        this.A2 = u16.e;
        this.B2 = 4;
        this.C2 = true;
        this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        cm.T(getWindow());
        y95 d = this.Y0.d(new oua(this, b5));
        this.J2 = d;
        if (Build.VERSION.SDK_INT < 31 || !hwa.f()) {
            this.I2 = null;
            jn0 jn0Var = new jn0(d, d, d);
            jn0Var.j = this.Y0;
            this.L2 = jn0Var;
            this.K2 = jn0Var;
            this.M2 = jn0Var;
        } else {
            jw3 jw3Var = new jw3(false);
            this.I2 = jw3Var;
            this.Y0.a(jw3Var);
            ca5 ca5Var = new ca5(d);
            ca5Var.f = d;
            ca5Var.d = jw3Var;
            ca5Var.e = -2;
            ca5 ca5Var2 = new ca5(d);
            ca5Var2.f = d;
            ca5Var2.d = jw3Var;
            ca5Var2.e = -3;
            jn0 jn0Var2 = new jn0(ca5Var, ca5Var, ca5Var);
            this.K2 = jn0Var2;
            jn0Var2.k = true;
            int M = fk6.e(262144) ? cm.M(8.0f) : cm.M(48.0f);
            jn0Var2.d = M;
            jn0Var2.e = M;
            jn0Var2.j = this.Y0;
            jn0 jn0Var3 = new jn0(ca5Var2, ca5Var2, ca5Var2);
            this.L2 = jn0Var3;
            jn0Var3.k = true;
            int M2 = cm.M(48.0f);
            jn0Var3.d = M2;
            jn0Var3.e = M2;
            b95 b95Var = this.Y0;
            jn0Var3.j = b95Var;
            jn0 jn0Var4 = new jn0(d, d, d);
            this.M2 = jn0Var4;
            jn0Var4.j = b95Var;
        }
        this.K0 = f6cVar;
        this.T1 = z4;
        this.a2 = cm.X(context);
        this.b2 = z3;
        byte b6 = 3;
        if (z3) {
            this.K0 = new x93(b6);
        }
        d.a(j6c.u0(j6c.X5, this.K0));
        this.Z1 = zw1Var;
        Drawable e = y40.e(context, R.drawable.sheet_shadow_round);
        this.L1 = e;
        int i5 = j6c.b5;
        this.d0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(j6c.u0(i5, this.K0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.Y = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            ug7 ug7Var = (ug7) arrayList.get(0);
            String q = gl3.q(ep7.s1(this.a).b2(ug7.B0(ug7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                ny6.v(sb, ep7.s1(this.a).S2, "/", q, "/");
                sb.append(ug7Var.f1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && ug7Var.E2()) {
                    strArr2[0] = y40.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.H1 = arrayList;
        this.G1 = new qva(this, context);
        this.h2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.I = true;
        this.A0 = new su(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ug7 ug7Var2 = (ug7) this.H1.get(i6);
                if (ug7Var2.H4()) {
                    this.J1 = (byte) 3;
                } else if (ug7Var2.X3()) {
                    byte b7 = ug7Var2.d4() ? (byte) 2 : (byte) 1;
                    this.J1 = b7;
                    if (b7 == 2) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (z) {
            this.f2 = true;
            TLRPC.TL_channels_exportMessageLink tL_channels_exportMessageLink = new TLRPC.TL_channels_exportMessageLink();
            tL_channels_exportMessageLink.id = ((ug7) arrayList.get(0)).f1();
            tL_channels_exportMessageLink.channel = ep7.s1(this.a).h1(((ug7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new ym7(this, context, (byte) 27));
        }
        fva fvaVar = new fva(this, context);
        this.x2 = fvaVar;
        this.b = fvaVar;
        fvaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, this.A2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.k1 = frameLayout;
        frameLayout.setBackground(new gva(this));
        if (this.b2 && this.i2[1] != null) {
            hva hvaVar = new hva(this, context);
            this.Q1 = hvaVar;
            frameLayout.addView(hvaVar, zdf.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        ky4 ky4Var = new ky4(context, this.K0);
        this.s2 = ky4Var;
        zua zuaVar = new zua(this, b2);
        n7 n7Var = ky4Var.r;
        n7Var.addTextChangedListener(zuaVar);
        n7Var.setHint(on6.M0(2131745038, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 25));
        ky4Var.setCloseButtonOnClickListener(new pua(this, b4));
        frameLayout.addView(ky4Var, zdf.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.t2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = j6c.d5;
        m7c.l(aVar, 5, i8, this.K0);
        byte b8 = 6;
        m7c.l(aVar, 6, j6c.k5, this.K0);
        m7c.l(aVar, 1, j6c.t6, null);
        m7c.l(aVar, 3, j6c.o8, null);
        aVar.setActionBarMenuOnItemClick(new h39(this, (byte) 16));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, zdf.e(-1, 58, 83));
        bn9 bn9Var = new bn9(context, this.K0);
        this.y1 = bn9Var;
        tg5 tg5Var = new tg5(4);
        this.C1 = tg5Var;
        bn9Var.setLayoutManager(tg5Var);
        tg5Var.O = new vua(this, b3);
        bn9Var.setOnScrollListener(new wua(this, b3));
        rva rvaVar = new rva(this, context);
        this.F1 = rvaVar;
        bn9Var.setAdapter(rvaVar);
        int i9 = j6c.u5;
        m7c.l(bn9Var, 21, i9, this.K0);
        bn9Var.setVerticalScrollBarEnabled(false);
        bn9Var.setHorizontalScrollBarEnabled(false);
        bn9Var.setOverScrollMode(2);
        bn9Var.setSelectorDrawableColor(0);
        bn9Var.setItemSelectorColorProvider(new ffa(b8));
        bn9Var.setPadding(0, 0, 0, cm.M(48.0f));
        bn9Var.setClipToPadding(false);
        bn9Var.i(new bt1(b));
        bn9Var.setOnItemClickListener(new pm9(this) { // from class: qua
            public final /* synthetic */ tva b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // pm9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b4;
                TLRPC.Dialog dialog2 = null;
                tva tvaVar = this.b;
                switch (b9) {
                    case 0:
                        ky4 ky4Var2 = tvaVar.s2;
                        HashMap hashMap = tvaVar.P1;
                        cu6 cu6Var = tvaVar.O1;
                        mva mvaVar = tvaVar.E1;
                        rva rvaVar2 = tvaVar.F1;
                        if (rvaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = tvaVar.w2;
                            if (dialog3 != null) {
                                cu6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                tvaVar.R0(2);
                                if (tvaVar.F2 || tvaVar.G2) {
                                    if (((TLRPC.Dialog) mvaVar.e.f(dialog3.id)) == null) {
                                        mvaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = mvaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    mvaVar.f();
                                    tvaVar.u2 = false;
                                    ky4Var2.r.setText("");
                                    tvaVar.x0(false);
                                }
                                for (int i11 = 0; i11 < tvaVar.E0().getChildCount(); i11++) {
                                    View childAt = tvaVar.E0().getChildAt(i11);
                                    if (childAt instanceof xva) {
                                        xva xvaVar = (xva) childAt;
                                        if (xvaVar.getCurrentDialog() == tvaVar.w2.id) {
                                            xvaVar.d(null, false, true);
                                            xvaVar.b(true, true);
                                        }
                                    }
                                }
                                tvaVar.y0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = rvaVar2.E(i10);
                            if (E != null && (dialog = tvaVar.w2) != null) {
                                long j = dialog.id;
                                boolean B2 = ep7.s1(tvaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = tvaVar.w2;
                                cu6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                tvaVar.R0(2);
                                if (tvaVar.F2 || tvaVar.G2) {
                                    if (((TLRPC.Dialog) mvaVar.e.f(dialog4.id)) == null) {
                                        mvaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = mvaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    mvaVar.f();
                                    tvaVar.u2 = false;
                                    ky4Var2.r.setText("");
                                    tvaVar.x0(false);
                                }
                                for (int i12 = 0; i12 < tvaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = tvaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof xva) {
                                        xva xvaVar2 = (xva) childAt2;
                                        if (xvaVar2.getCurrentDialog() == tvaVar.w2.id) {
                                            xvaVar2.d(E, B2, true);
                                            xvaVar2.b(true, true);
                                        }
                                    }
                                }
                                tvaVar.y0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = tvaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                tvaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            qva qvaVar = tvaVar.G1;
                            tva tvaVar2 = qvaVar.O;
                            int i14 = qvaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = qvaVar.d.size();
                                    ArrayList arrayList5 = qvaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((iva) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = qvaVar.e.d;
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
                                    tvaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < tvaVar2.y2.size()) {
                                    TLObject tLObject2 = ((zq3) tvaVar2.y2.get(i16)).a;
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
        bn9Var.setVisibility(8);
        this.b.addView(bn9Var, zdf.e(-1, -1, 51));
        uua uuaVar2 = new uua(this, context, this.K0, b4);
        this.z1 = uuaVar2;
        uuaVar2.setSelectorDrawableColor(0);
        uuaVar2.setItemSelectorColorProvider(new ffa(b8));
        uuaVar2.setPadding(0, 0, 0, cm.M(48.0f));
        uuaVar2.setClipToPadding(false);
        getContext();
        tg5 tg5Var2 = new tg5(4);
        this.B1 = tg5Var2;
        uuaVar2.setLayoutManager(tg5Var2);
        this.N2 = new uc0(this, (byte) 12);
        tg5Var2.O = new vua(this, b4);
        uuaVar2.setHorizontalScrollBarEnabled(false);
        uuaVar2.setVerticalScrollBarEnabled(false);
        uuaVar2.setOverScrollMode(2);
        uuaVar2.i(new bt1((byte) 13));
        this.b.addView(uuaVar2, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        mva mvaVar = new mva(this, context);
        this.E1 = mvaVar;
        uuaVar2.setAdapter(mvaVar);
        m7c.l(uuaVar2, 21, i9, this.K0);
        uuaVar2.setOnItemClickListener(new pm9(this) { // from class: qua
            public final /* synthetic */ tva b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // pm9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b2;
                TLRPC.Dialog dialog2 = null;
                tva tvaVar = this.b;
                switch (b9) {
                    case 0:
                        ky4 ky4Var2 = tvaVar.s2;
                        HashMap hashMap = tvaVar.P1;
                        cu6 cu6Var = tvaVar.O1;
                        mva mvaVar2 = tvaVar.E1;
                        rva rvaVar2 = tvaVar.F1;
                        if (rvaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = tvaVar.w2;
                            if (dialog3 != null) {
                                cu6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                tvaVar.R0(2);
                                if (tvaVar.F2 || tvaVar.G2) {
                                    if (((TLRPC.Dialog) mvaVar2.e.f(dialog3.id)) == null) {
                                        mvaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = mvaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    mvaVar2.f();
                                    tvaVar.u2 = false;
                                    ky4Var2.r.setText("");
                                    tvaVar.x0(false);
                                }
                                for (int i11 = 0; i11 < tvaVar.E0().getChildCount(); i11++) {
                                    View childAt = tvaVar.E0().getChildAt(i11);
                                    if (childAt instanceof xva) {
                                        xva xvaVar = (xva) childAt;
                                        if (xvaVar.getCurrentDialog() == tvaVar.w2.id) {
                                            xvaVar.d(null, false, true);
                                            xvaVar.b(true, true);
                                        }
                                    }
                                }
                                tvaVar.y0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = rvaVar2.E(i10);
                            if (E != null && (dialog = tvaVar.w2) != null) {
                                long j = dialog.id;
                                boolean B2 = ep7.s1(tvaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = tvaVar.w2;
                                cu6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                tvaVar.R0(2);
                                if (tvaVar.F2 || tvaVar.G2) {
                                    if (((TLRPC.Dialog) mvaVar2.e.f(dialog4.id)) == null) {
                                        mvaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = mvaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    mvaVar2.f();
                                    tvaVar.u2 = false;
                                    ky4Var2.r.setText("");
                                    tvaVar.x0(false);
                                }
                                for (int i12 = 0; i12 < tvaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = tvaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof xva) {
                                        xva xvaVar2 = (xva) childAt2;
                                        if (xvaVar2.getCurrentDialog() == tvaVar.w2.id) {
                                            xvaVar2.d(E, B2, true);
                                            xvaVar2.b(true, true);
                                        }
                                    }
                                }
                                tvaVar.y0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = tvaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                tvaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            qva qvaVar = tvaVar.G1;
                            tva tvaVar2 = qvaVar.O;
                            int i14 = qvaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = qvaVar.d.size();
                                    ArrayList arrayList5 = qvaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((iva) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = qvaVar.e.d;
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
                                    tvaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < tvaVar2.y2.size()) {
                                    TLObject tLObject2 = ((zq3) tvaVar2.y2.get(i16)).a;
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
        uuaVar2.setOnScrollListener(new wua(this, b4));
        this.Y0.b(uuaVar2);
        uua uuaVar3 = new uua(this, context, this.K0, b2);
        this.A1 = uuaVar3;
        uuaVar3.setItemSelectorColorProvider(new ffa(b8));
        uuaVar3.setSelectorDrawableColor(0);
        uuaVar3.setPadding(0, 0, 0, cm.M(48.0f));
        uuaVar3.setClipToPadding(false);
        getContext();
        hl4 hl4Var = new hl4(4, 0, uuaVar3);
        this.D1 = hl4Var;
        uuaVar3.setLayoutManager(hl4Var);
        hl4Var.O = new vua(this, b2);
        uuaVar3.setOnItemClickListener(new pm9(this) { // from class: qua
            public final /* synthetic */ tva b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // pm9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b3;
                TLRPC.Dialog dialog2 = null;
                tva tvaVar = this.b;
                switch (b9) {
                    case 0:
                        ky4 ky4Var2 = tvaVar.s2;
                        HashMap hashMap = tvaVar.P1;
                        cu6 cu6Var = tvaVar.O1;
                        mva mvaVar2 = tvaVar.E1;
                        rva rvaVar2 = tvaVar.F1;
                        if (rvaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = tvaVar.w2;
                            if (dialog3 != null) {
                                cu6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                tvaVar.R0(2);
                                if (tvaVar.F2 || tvaVar.G2) {
                                    if (((TLRPC.Dialog) mvaVar2.e.f(dialog3.id)) == null) {
                                        mvaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = mvaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    mvaVar2.f();
                                    tvaVar.u2 = false;
                                    ky4Var2.r.setText("");
                                    tvaVar.x0(false);
                                }
                                for (int i11 = 0; i11 < tvaVar.E0().getChildCount(); i11++) {
                                    View childAt = tvaVar.E0().getChildAt(i11);
                                    if (childAt instanceof xva) {
                                        xva xvaVar = (xva) childAt;
                                        if (xvaVar.getCurrentDialog() == tvaVar.w2.id) {
                                            xvaVar.d(null, false, true);
                                            xvaVar.b(true, true);
                                        }
                                    }
                                }
                                tvaVar.y0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = rvaVar2.E(i10);
                            if (E != null && (dialog = tvaVar.w2) != null) {
                                long j = dialog.id;
                                boolean B2 = ep7.s1(tvaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = tvaVar.w2;
                                cu6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                tvaVar.R0(2);
                                if (tvaVar.F2 || tvaVar.G2) {
                                    if (((TLRPC.Dialog) mvaVar2.e.f(dialog4.id)) == null) {
                                        mvaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = mvaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    mvaVar2.f();
                                    tvaVar.u2 = false;
                                    ky4Var2.r.setText("");
                                    tvaVar.x0(false);
                                }
                                for (int i12 = 0; i12 < tvaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = tvaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof xva) {
                                        xva xvaVar2 = (xva) childAt2;
                                        if (xvaVar2.getCurrentDialog() == tvaVar.w2.id) {
                                            xvaVar2.d(E, B2, true);
                                            xvaVar2.b(true, true);
                                        }
                                    }
                                }
                                tvaVar.y0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = tvaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                tvaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            qva qvaVar = tvaVar.G1;
                            tva tvaVar2 = qvaVar.O;
                            int i14 = qvaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = qvaVar.d.size();
                                    ArrayList arrayList5 = qvaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((iva) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = qvaVar.e.d;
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
                                    tvaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < tvaVar2.y2.size()) {
                                    TLObject tLObject2 = ((zq3) tvaVar2.y2.get(i16)).a;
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
        uuaVar3.setHasFixedSize(true);
        uuaVar3.setItemAnimator(null);
        uuaVar3.setHorizontalScrollBarEnabled(false);
        uuaVar3.setVerticalScrollBarEnabled(false);
        uuaVar3.setOnScrollListener(new wua(this, b2));
        uuaVar3.i(new bt1((byte) 14));
        uuaVar3.setAdapter(this.G1);
        m7c.l(uuaVar3, 21, i9, this.K0);
        this.r2 = new fm9(uuaVar3, true);
        js4 js4Var = new js4(context, this.K0);
        js4Var.setViewType(12);
        rkb rkbVar = new rkb(context, js4Var, 1, this.K0);
        this.K1 = rkbVar;
        rkbVar.addView(js4Var, 0);
        rkbVar.setAnimateLayoutChange(true);
        rkbVar.e(false, false);
        boolean z5 = this.b2;
        h7b h7bVar = rkbVar.d;
        if (z5) {
            m7c.X(h7bVar, j6c.Wg, this.K0);
        }
        h7bVar.setText(on6.M0(2131747777, null));
        uuaVar3.setEmptyView(rkbVar);
        uuaVar3.setHideIfEmpty(false);
        uuaVar3.a2 = true;
        uuaVar3.b2 = false;
        this.b.addView(rkbVar, zdf.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(uuaVar3, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        l69 l69Var = new l69(b8, context, this);
        this.r1 = l69Var;
        this.b.addView(l69Var, zdf.e(-1, v18.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cm.h1(), 51);
        layoutParams.topMargin = cm.M((!this.b2 || this.i2[1] == null) ? 58.0f : 111.0f);
        this.M1[0] = new View(context);
        View view = this.M1[0];
        int i10 = j6c.P5;
        m7c.h(i10, this.K0, view);
        this.M1[0].setAlpha(0.0f);
        this.M1[0].setTag(1);
        this.b.addView(this.M1[0], layoutParams);
        this.b.addView(frameLayout, zdf.e(-1, (!this.b2 || this.i2[1] == null) ? 58 : v18.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, cm.h1(), 83);
        layoutParams2.bottomMargin = cm.M(48.0f);
        this.M1[1] = new View(context);
        m7c.h(i10, this.K0, this.M1[1]);
        this.M1[1].setLayoutParams(layoutParams2);
        if (this.h2 || this.i2[0] != null) {
            f = 4.0f;
            if (this.b2) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.p1 = frameLayout2;
                f2 = 9.0f;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.s1 = frameLayout3;
                frameLayout2.addView(frameLayout3, zdf.d(-1, -1.0f, v18.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, zdf.e(-1, -1, v18.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                nkf.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new nua(this, (byte) 4));
                t3b t3bVar = new t3b(context);
                this.t1 = t3bVar;
                t3bVar.setTextSize(15);
                m7c.W(t3bVar, j6c.Cl, this.K0);
                t3bVar.setEllipsizeByGradient(true);
                Q0();
                linearLayout3.addView(t3bVar, zdf.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                m7c.X(textView, j6c.A6, this.K0);
                textView.setText(on6.M0(2131751726, null).toUpperCase());
                textView.setPadding(cm.M(9.0f), 0, cm.M(9.0f), 0);
                textView.setTypeface(cm.o());
                textView.setGravity(17);
                int i11 = j6c.c6;
                w2a V = j6c.V(j6c.u0(i11, this.K0), 4, 4);
                i7c M3 = m7c.M(i11);
                f6c f6cVar2 = this.K0;
                textView.setBackground(V);
                uuaVar = uuaVar3;
                m7c.j(textView, V, null, M3, f6cVar2);
                linearLayout3.addView(textView, zdf.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new nua(this, (byte) 5));
                nkf.a(textView);
                this.b.addView(frameLayout2, zdf.e(-1, 58, 83));
                ArrayList arrayList2 = this.H1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((ug7) this.H1.get(0)).k != null && ((ug7) this.H1.get(0)).k.forwards > 0) {
                    final ug7 ug7Var3 = (ug7) this.H1.get(0);
                    if (dg2.N(ep7.s1(this.a).M0(Long.valueOf(-ug7.B0(ug7Var3.k)))) && !ug7.q3(ug7Var3.k)) {
                        final byte b9 = 0;
                        linearLayout = le9.k(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: tua
                            public final /* synthetic */ tva b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b10 = b9;
                                ug7 ug7Var4 = ug7Var3;
                                tva tvaVar = this.b;
                                switch (b10) {
                                    case 0:
                                        e eVar = tvaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            tvaVar.dismiss();
                                            eVar.presentFragment(new ej7(ug7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = tvaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            tvaVar.dismiss();
                                            eVar2.presentFragment(new ej7(ug7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(cm.M(8.0f), cm.M(4.0f), cm.M(8.0f), cm.M(4.0f));
                        w2a V2 = j6c.V(j6c.u0(i11, this.K0), 6, 6);
                        i7c M4 = m7c.M(i11);
                        f6c f6cVar3 = this.K0;
                        linearLayout.setBackground(V2);
                        m7c.j(linearLayout, V2, null, M4, f6cVar3);
                        nkf.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = j6c.El;
                        m7c.s(imageView, i12, this.K0, PorterDuff.Mode.SRC_IN);
                        linearLayout.addView(imageView, zdf.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        m7c.X(textView2, i12, this.K0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(on6.E(ug7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, zdf.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, zdf.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, zdf.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                i2 = 11;
                linearLayout = null;
                linearLayout2.addView(linearLayout3, zdf.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                uuaVar = uuaVar3;
                f2 = 9.0f;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.p1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.s1 = frameLayout5;
                frameLayout4.addView(frameLayout5, zdf.d(-1, -1.0f, v18.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = j6c.c6;
                w2a V3 = j6c.V(j6c.u0(i13, this.K0), 20, 20);
                i7c M5 = m7c.M(i13);
                f6c f6cVar4 = this.K0;
                textView3.setBackground(V3);
                m7c.j(textView3, V3, null, M5, f6cVar4);
                m7c.X(textView3, this.b2 ? j6c.Yg : j6c.h5, this.K0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
                textView3.setTypeface(cm.o());
                textView3.setGravity(17);
                if (!this.b2 || this.i2[1] == null) {
                    textView3.setText(on6.M0(2131751721, null).toUpperCase());
                } else {
                    textView3.setText(on6.M0(2131742905, null).toUpperCase());
                }
                textView3.setOnClickListener(new nua(this, (byte) 6));
                frameLayout5.addView(textView3, zdf.e(-1, -1, v18.D1));
                this.b.addView(frameLayout4, zdf.e(-1, 58, 87));
                ArrayList arrayList3 = this.H1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((ug7) this.H1.get(0)).k != null && ((ug7) this.H1.get(0)).k.forwards > 0) {
                    final ug7 ug7Var4 = (ug7) this.H1.get(0);
                    if (dg2.N(ep7.s1(this.a).M0(Long.valueOf(-ug7.B0(ug7Var4.k)))) && !ug7.q3(ug7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.w1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        w2a V4 = j6c.V(j6c.u0(this.b2 ? j6c.Ng : i13, this.K0), 20, 20);
                        i7c M6 = m7c.M(this.b2 ? j6c.Ng : i13);
                        f6c f6cVar5 = this.K0;
                        linearLayout4.setBackground(V4);
                        m7c.j(linearLayout4, V4, null, M6, f6cVar5);
                        frameLayout5.addView(linearLayout4, zdf.e(-2, -1, 21));
                        final byte b10 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: tua
                            public final /* synthetic */ tva b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b102 = b10;
                                ug7 ug7Var42 = ug7Var4;
                                tva tvaVar = this.b;
                                switch (b102) {
                                    case 0:
                                        e eVar = tvaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            tvaVar.dismiss();
                                            eVar.presentFragment(new ej7(ug7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = tvaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            tvaVar.dismiss();
                                            eVar2.presentFragment(new ej7(ug7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        m7c.s(imageView2, this.b2 ? j6c.Yg : j6c.h5, this.K0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, zdf.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(ug7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        m7c.X(textView4, this.b2 ? j6c.Yg : j6c.h5, this.K0);
                        textView4.setGravity(16);
                        textView4.setTypeface(cm.o());
                        linearLayout4.addView(textView4, zdf.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.M1[1].setAlpha(0.0f);
            uuaVar = uuaVar3;
            f = 4.0f;
            f2 = 9.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.u1 = frameLayout6;
        this.b.addView(frameLayout6, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.s1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.v1 = frameLayout7;
        this.b.addView(frameLayout7, zdf.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        xua xuaVar = new xua(this, context, (byte) 0);
        this.l1 = xuaVar;
        xuaVar.setWillNotDraw(false);
        xuaVar.setAlpha(0.0f);
        xuaVar.setVisibility(4);
        this.b.addView(xuaVar, zdf.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        xuaVar.setOnTouchListener(new a72((byte) 20));
        az0 az0Var = this.c;
        boolean z6 = cm.B(j6c.u0(j6c.b5, this.K0)) > 0.721f;
        this.R2 = z6;
        cm.m3(az0Var, z6);
        yua yuaVar = new yua(this, context, fvaVar, this.K0);
        this.m1 = yuaVar;
        yuaVar.N = true;
        if (this.b2) {
            lz3 editText = yuaVar.getEditText();
            int i14 = j6c.Wg;
            editText.setTextColor(j6c.u0(i14, this.K0));
            yuaVar.getEditText().setCursorColor(j6c.u0(i14, this.K0));
        }
        yuaVar.setHint(on6.M0(2131745060, null));
        yuaVar.v();
        yuaVar.setPadding(0, 0, cm.M(84.0f), 0);
        xuaVar.addView(yuaVar, zdf.e(-1, -2, 51));
        xuaVar.setClipChildren(false);
        xuaVar.setClipToPadding(false);
        yuaVar.setClipChildren(false);
        yuaVar.getEditText().addTextChangedListener(new zua(this, (byte) 0));
        xua xuaVar2 = new xua(this, context, (byte) 1);
        this.o1 = xuaVar2;
        xuaVar2.setFocusable(true);
        xuaVar2.setFocusableInTouchMode(true);
        xuaVar2.setVisibility(4);
        xuaVar2.setScaleX(0.2f);
        xuaVar2.setScaleY(0.2f);
        xuaVar2.setAlpha(0.0f);
        this.b.addView(xuaVar2, zdf.e(v18.u1, 50, 85));
        ln3 ln3Var = new ln3(this, context, this.K0);
        this.n1 = ln3Var;
        int M7 = cm.M(52.0f);
        int M8 = cm.M(38.0f);
        ln3Var.O = M7;
        ln3Var.P = M8;
        float M9 = cm.M(1.0f);
        float M10 = cm.M(6.0f);
        ln3Var.S = M9;
        ln3Var.T = M10;
        ln3Var.w0 = true;
        xuaVar2.addView(ln3Var, zdf.g());
        ln3Var.setOnClickListener(new nua(this, (byte) 0));
        ln3Var.setOnLongClickListener(new au(this, (byte) 17));
        this.d2.setTextSize(cm.M(12.0f));
        this.d2.setTypeface(cm.o());
        if (num != null) {
            this.V1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.W1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.X1 = linearLayout5;
            linearLayout5.setPadding(cm.M(12.0f), cm.M(f), cm.M(12.0f), cm.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = j6c.c6;
            w2a V5 = j6c.V(j6c.u0(i15, this.K0), 6, 6);
            i7c M11 = m7c.M(i15);
            f6c f6cVar6 = this.K0;
            linearLayout5.setBackground(V5);
            m7c.j(linearLayout5, V5, null, M11, f6cVar6);
            ck2 ck2Var = new ck2(24, this.K0, context);
            this.Y1 = ck2Var;
            ck2Var.b(j6c.b7, j6c.d7, j6c.e7);
            ck2Var.setDrawUnchecked(true);
            ck2Var.a(false, false);
            ck2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(ck2Var, zdf.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            m7c.X(textView5, i8, this.K0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(on6.Z(2131743100, cm.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, zdf.t(-2, -2, 16, 9, 0, 0, 0));
            nkf.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new nua(this, (byte) 1));
            frameLayout8.addView(linearLayout5, zdf.e(-2, -2, 17));
            if (this.p1 == null) {
                View view2 = new View(context);
                m7c.h(j6c.X6, this.K0, view2);
                frameLayout8.addView(view2, zdf.a(-1.0f, this.b2 ? 0.66f : 1.0f / cm.p, 55));
            }
            this.b.addView(frameLayout8, zdf.e(-1, 58, 83));
            if (this.p1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        rn0 rn0Var = new rn0(this.M2.b(l69Var, null));
        this.P2 = rn0Var;
        if (hwa.f()) {
            fk6.e(262144);
        }
        rn0Var.b(cm.M(72.0f), true);
        hn0 b11 = this.L2.b(this.x2, pfe.f(this.K0));
        this.O2 = b11;
        b11.Y = true;
        b11.t(cm.M(29.0f), cm.M(29.0f), 0.0f, 0.0f);
        b11.v(cm.M(32.0f));
        b11.W.g = 0.4f;
        b11.o();
        hn0 b12 = this.K2.b(xuaVar, pfe.f(this.K0));
        this.Q2 = b12;
        b12.s(cm.M(22.0f));
        b12.r(cm.M(f2));
        xuaVar.setPadding(cm.M(f2), cm.M(7.0f), cm.M(f2), cm.M(7.0f));
        FrameLayout frameLayout9 = this.s1;
        if (frameLayout9 != null) {
            hn0 b13 = this.K2.b(frameLayout9, pfe.f(this.K0));
            b13.r(cm.M(f2));
            b13.s(cm.M(22.0f));
            this.s1.setBackground(b13);
            this.s1.setPadding(cm.M(f2), cm.M(f2), cm.M(f2), cm.M(f2));
        }
        FrameLayout frameLayout10 = this.W1;
        if (frameLayout10 != null) {
            hn0 b14 = this.K2.b(frameLayout10, pfe.f(this.K0));
            b14.r(cm.M(f2));
            b14.s(cm.M(22.0f));
            this.W1.setBackground(b14);
            this.W1.setPadding(cm.M(f2), cm.M(f2), cm.M(f2), cm.M(f2));
        }
        R0(0);
        bp3.F4(k5.a(this.a));
        if (mvaVar.d.isEmpty()) {
            v18.f(this.a).b(this, v18.r);
        }
        int i16 = this.a;
        byte b15 = 0;
        sr7.a0(i16).a.b(new cu(i16, (int) b15, (Object) new ava(this), (byte) 6));
        l47.d0(this.a).P0(true);
        this.Y0.i(this.b);
        this.Y0.a = new oua(this, b15);
        cm.T3(1.0f, uuaVar2, true, false);
        cm.T3(1.0f, uuaVar, false, false);
        az0 az0Var2 = this.c;
        oua ouaVar = new oua(this, (byte) 1);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(az0Var2, ouaVar);
    }

    public static tva B0(Context context, ug7 ug7Var, String str, boolean z, String str2) {
        return new tva(context, ug7Var != null ? ny6.r(ug7Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, f6c f6cVar) {
        int u0 = j6c.u0(i, f6cVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            m7c.R(childAt, j6c.V(u0, i4, i3), null, m7c.M(i), f6cVar);
            i2++;
        }
    }

    public final void A0() {
        boolean z = false;
        if (this.e2 == null && this.i2[0] == null) {
            return;
        }
        try {
            ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", D0()));
            jva jvaVar = this.m2;
            if ((jvaVar == null || !jvaVar.r0()) && (this.a2 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.a2).H0(new mc4((byte) 7, z));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // jz0
    public void C() {
        super.C();
        yua yuaVar = this.m1;
        if (yuaVar != null) {
            yuaVar.q();
        }
    }

    public final int C0() {
        uua uuaVar = this.z1;
        if (uuaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = uuaVar.getChildAt(0);
        lm9 lm9Var = (lm9) uuaVar.J(childAt);
        if (lm9Var == null) {
            return -1000;
        }
        int paddingTop = uuaVar.getPaddingTop();
        if (lm9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.i2;
        hva hvaVar = this.Q1;
        if (hvaVar != null) {
            str = strArr[hvaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        ck2 ck2Var = this.Y1;
        if (ck2Var != null && ck2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", cm.o0(this.V1)).build().toString();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final bn9 E0() {
        return (this.F2 || this.G2) ? this.A1 : this.z1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        bn9 bn9Var = this.y1;
        bn9Var.setPivotX(width);
        bn9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        bn9Var.setScaleX(f3);
        bn9Var.setScaleY(f3);
        bn9Var.setAlpha(f);
        bn9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        ky4 ky4Var = this.s2;
        ky4Var.setPivotX(ky4Var.getWidth() / 2.0f);
        ky4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        ky4Var.setScaleX(f6);
        ky4Var.setScaleY(f6);
        ky4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-cm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(cm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(cm.M(16.0f) * f5);
        aVar.setAlpha(f);
        bn9Var.getLocationInWindow(iArr);
        float interpolation = i83.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof xva) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < bn9Var.getChildCount(); i2++) {
            View childAt2 = bn9Var.getChildAt(i2);
            if (childAt2 instanceof dwa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((bn9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
            }
        }
        this.b.requestLayout();
        E0.invalidate();
    }

    public final void I0(boolean z) {
        byte b = 0;
        View[] viewArr = this.M1;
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
        AnimatorSet[] animatorSetArr = this.N1;
        AnimatorSet animatorSet = animatorSetArr[0];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[0] = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(viewArr[0], (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        animatorSetArr[0].setDuration(150L);
        animatorSetArr[0].addListener(new dva(this, z, b));
        animatorSetArr[0].start();
    }

    @Override // jz0
    public final int J() {
        return this.b.getMeasuredHeight() - this.R1;
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        pva pvaVar;
        if (dialog instanceof lva) {
            H0(view);
            return;
        }
        if (((view instanceof xva) && ((xva) view).J) || ((view instanceof cb9) && ((cb9) view).r0)) {
            N0(dialog.id, view);
            return;
        }
        bn9 bn9Var = this.y1;
        if (bn9Var.getVisibility() != 8 || (activity = this.a2) == null) {
            return;
        }
        boolean y = gl3.y(dialog.id);
        byte b = this.J1;
        if (y) {
            TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (dg2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = ep7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!dg2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = on6.M0(2131745194, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M03;
                    if (b == 3) {
                        if (dg2.P(10, M0)) {
                            eeVar.X = on6.M0(2131751043, null);
                        } else {
                            eeVar.X = on6.M0(2131751044, null);
                        }
                    } else if (b != 2) {
                        eeVar.X = on6.M0(2131752408, null);
                    } else if (this.h2) {
                        eeVar.X = on6.M0(2131746193, null);
                    } else if (dg2.P(10, M0)) {
                        eeVar.X = on6.M0(2131751051, null);
                    } else {
                        eeVar.X = on6.M0(2131751052, null);
                    }
                    wz8.z(null, 2131747437, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (gl3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = on6.M0(2131745194, null);
            ee eeVar2 = alertDialog$Builder2.a;
            eeVar2.V = M04;
            if (b == 3) {
                eeVar2.X = on6.M0(2131743610, null);
            } else if (b != 0) {
                eeVar2.X = on6.M0(2131746782, null);
            } else {
                eeVar2.X = on6.M0(2131748789, null);
            }
            wz8.z(null, 2131747437, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        cu6 cu6Var = this.O1;
        if (cu6Var.h(j) >= 0) {
            cu6Var.l(dialog.id);
            this.P1.remove(dialog);
            if (view instanceof cb9) {
                ((cb9) view).w(false, true);
            } else if (view instanceof xva) {
                ((xva) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = ep7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((muc.w(X1) && (((l = ep7.s1(this.a).m4.l(-X1.id)) != null && !l.isEmpty()) || !ep7.s1(this.a).m4.e(-X1.id))) || (gl3.y(dialog.id) && (dg2.c0(M05) || (dg2.p0(M05) && dg2.A(this.a, M05, 24))))) {
                this.w2 = dialog;
                this.C1.g1(0, this.j2 - bn9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                bva bvaVar = new bva(this, dialog, atomicReference, view);
                atomicReference.set(new y49((Object) this, (Object) atomicReference, (Object) bvaVar, (Object) dialog, (byte) 27));
                v18 f = v18.f(this.a);
                int i = v18.v5;
                f.a(bvaVar, i);
                ArrayList l2 = ep7.s1(this.a).m4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    bvaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    ep7.s1(i2).m4.o(-dialog.id);
                    cm.g3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            cu6Var.k(dialog.id, dialog);
            if (view instanceof cb9) {
                ((cb9) view).w(true, true);
            } else if (view instanceof xva) {
                ((xva) view).b(true, true);
            }
            R0(2);
            long j2 = ztc.h(this.a).n;
            if (this.F2) {
                mva mvaVar = this.E1;
                cu6 cu6Var2 = mvaVar.e;
                ArrayList arrayList = mvaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) cu6Var2.f(dialog.id);
                if (dialog2 == null) {
                    mvaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                mvaVar.f();
                this.u2 = false;
                ky4 ky4Var = this.s2;
                ky4Var.r.setText("");
                x0(false);
                cm.w1(ky4Var.r);
            }
        }
        qva qvaVar = this.G1;
        if (qvaVar == null || (pvaVar = qvaVar.L) == null) {
            return;
        }
        pvaVar.m(0, pvaVar.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    public final void K0(final boolean z) {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            cu6 cu6Var = this.O1;
            int m = cu6Var.m();
            xua xuaVar = this.l1;
            yua yuaVar = this.m1;
            if (i3 >= m) {
                Editable text = yuaVar.getText();
                sz3 sz3Var = yuaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = l47.d0(this.a).Y(charSequenceArr, true, true);
                ck2 ck2Var = this.Y1;
                int i4 = (ck2Var == null || !ck2Var.a.q) ? -1 : this.V1;
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i = 0;
                    while (i2 < cu6Var.m()) {
                        long j = cu6Var.j(i2);
                        long M1 = ep7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = gl3.j(ep7.s1(this.a).P2(j));
                        }
                        if (xuaVar.getTag() != null && sz3Var.length() > 0 && M1 > 0) {
                            i++;
                        }
                        if (M1 > 0) {
                            i++;
                        }
                        if (M1 > 0 && !arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                        }
                        i2++;
                    }
                } else {
                    hva hvaVar = this.Q1;
                    ?? r9 = hvaVar != null ? hvaVar.e : 0;
                    if (this.z2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < cu6Var.m()) {
                            long j2 = cu6Var.j(i5);
                            long M12 = ep7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = gl3.j(ep7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.z2 != null && xuaVar.getTag() != null && sz3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
                                i6++;
                            }
                            if (M12 > 0) {
                                i6++;
                            }
                            if (M12 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                                arrayList.add(Long.valueOf(j2));
                            }
                            i5++;
                            i2 = i7;
                        }
                        i = i6;
                    } else {
                        int i8 = 0;
                        if (this.I1[r9] != null) {
                            for (int i9 = 0; i9 < cu6Var.m(); i9++) {
                                long j3 = cu6Var.j(i9);
                                long M13 = ep7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = gl3.j(ep7.s1(this.a).P2(j3));
                                }
                                if (xuaVar.getTag() != null && sz3Var.length() > 0 && M13 > 0) {
                                    i8++;
                                }
                                if (M13 > 0) {
                                    i8++;
                                }
                                if (M13 > 0 && !arrayList.contains(Long.valueOf(j3))) {
                                    arrayList.add(Long.valueOf(j3));
                                }
                            }
                        }
                        i = i8;
                    }
                }
                final int i10 = i4;
                ek.Z(this.a, arrayList, i, new yvc() { // from class: sua
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [f6c] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // yvc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        ug7 ug7Var;
                        yua yuaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        ug7 ug7Var2;
                        loa b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        ug7 ug7Var3;
                        ug7 ug7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        tva tvaVar = tva.this;
                        String[] strArr2 = tvaVar.I1;
                        xua xuaVar2 = tvaVar.l1;
                        yua yuaVar3 = tvaVar.m1;
                        HashMap hashMap3 = tvaVar.P1;
                        Long l3 = 0L;
                        cu6 cu6Var2 = tvaVar.O1;
                        ArrayList arrayList4 = tvaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= cu6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = cu6Var2.j(i15);
                                boolean B2 = ep7.s1(tvaVar.a).B2(j7);
                                xua xuaVar3 = xuaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(cu6Var2.f(j7));
                                if (tL_forumTopic2 == null || !B2) {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = gl3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    ug7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    ug7Var3 = new ug7(tvaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (ug7Var3 != null) {
                                    ug7Var3.p = true;
                                }
                                if (xuaVar3.getTag() == null || yuaVar3.a.length() <= 0) {
                                    ug7Var4 = ug7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    ug7Var4 = ug7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    loa b2 = loa.b(charSequence == null ? null : charSequence.toString(), j7, ug7Var4, ug7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.S = l5 == null ? 0L : l5.longValue();
                                    b2.T = j6;
                                    noa.B(tvaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = noa.B(tvaVar.a).p0(tvaVar.H1, j7, !tvaVar.C2, false, z10, 0, 0, ug7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (cu6Var2.m() == 1) {
                                    ek.q0(p0, r11, tvaVar.Z1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                xuaVar2 = xuaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) cu6Var2.f(longValue2);
                                cu6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!cu6Var2.i()) {
                                tvaVar.G0(cu6Var2, arrayList2.size(), cu6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(cu6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            hva hvaVar2 = tvaVar.Q1;
                            ?? r12 = hvaVar2 != null ? hvaVar2.e : 0;
                            if (tvaVar.z2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < cu6Var2.m()) {
                                    long j8 = cu6Var2.j(i17);
                                    boolean B22 = ep7.s1(tvaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(cu6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !B22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = gl3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || B22) {
                                        i13 = i17;
                                        l = l6;
                                        ug7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        ug7Var2 = new ug7(tvaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (tvaVar.z2 != null) {
                                        if (xuaVar2.getTag() != null && yuaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            ug7 ug7Var5 = ug7Var2;
                                            ug7Var2 = ug7Var5;
                                            noa.B(tvaVar.a).q0(loa.b(charSequenceArr3[0].toString(), j8, null, ug7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = loa.b(null, j8, ug7Var2, ug7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = tvaVar.z2;
                                    } else if (xuaVar2.getTag() == null || yuaVar3.a.length() <= 0) {
                                        b = loa.b(strArr[r12], j8, ug7Var2, ug7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = loa.b(charSequence2 == null ? null : charSequence2.toString(), j8, ug7Var2, ug7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.S = l == null ? 0L : l.longValue();
                                    b.T = j5;
                                    noa.B(tvaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < cu6Var2.m()) {
                                    long j9 = cu6Var2.j(i18);
                                    boolean B23 = ep7.s1(tvaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(cu6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !B23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = gl3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || B23) {
                                        z3 = z14;
                                        c = 0;
                                        ug7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        ug7Var = new ug7(tvaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (xuaVar2.getTag() == null || yuaVar3.a.length() <= 0) {
                                        yuaVar2 = yuaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        loa b3 = loa.b(charSequence3 == null ? null : charSequence3.toString(), j9, ug7Var, ug7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            yuaVar2 = yuaVar3;
                                            longValue = 0;
                                        } else {
                                            yuaVar2 = yuaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.S = longValue;
                                        b3.T = j4;
                                        noa.B(tvaVar.a).q0(b3);
                                    }
                                    ug7 ug7Var6 = ug7Var;
                                    loa b4 = loa.b(strArr2[r12], j9, ug7Var6, ug7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.S = l7 == null ? 0L : l7.longValue();
                                    b4.T = j4;
                                    noa.B(tvaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    yuaVar3 = yuaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                tvaVar.G0(cu6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(cu6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            tvaVar.G0(cu6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(cu6Var2.n(i11)), !z2);
                        }
                        jva jvaVar = tvaVar.m2;
                        if (jvaVar != null) {
                            jvaVar.L();
                        }
                        tvaVar.dismiss();
                    }
                });
                return;
            }
            if (ek.h(getContext(), this.a, cu6Var.j(i3), xuaVar.getTag() != null && yuaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void M0(boolean z) {
        xua xuaVar = this.l1;
        byte b = 1;
        if (z == (xuaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        xuaVar.setTag(z ? 1 : null);
        yua yuaVar = this.m1;
        if (yuaVar.getEditText().isFocused()) {
            cm.w1(yuaVar.getEditText());
        }
        yuaVar.m(true);
        FrameLayout frameLayout = this.W1;
        xua xuaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            xuaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            xuaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = c2d.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = c2d.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.x1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(xuaVar, (Property<xua, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(xuaVar2, (Property<xua, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(xuaVar2, (Property<xua, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(xuaVar2, (Property<xua, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.M1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.s1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.b2 && z) {
                f = cm.M(this.X1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.x1.playTogether(arrayList);
        this.x1.setInterpolator(new DecelerateInterpolator());
        this.x1.setDuration(180L);
        this.x1.addListener(new dva(this, z, b));
        this.x1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.B2;
        this.B2 = i;
        cm.D3(i, view, null);
        uy0.H.a();
        String r = j >= 0 ? muc.r(ep7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean N3 = ep7.s1(this.a).N3();
        f6c f6cVar = this.K0;
        byte b = 1;
        FrameLayout frameLayout = this.u1;
        (N3 ? new d51(frameLayout, f6cVar).Q(R.raw.star_premium_2, 36, cm.V2(on6.a0(null, null, 2131743282, r))) : new d51(frameLayout, f6cVar).K(R.raw.star_premium_2, cm.V2(on6.a0(null, null, 2131743282, r)), on6.M0(2131743281, null), new pua(this, b))).j();
    }

    public final void O0() {
        kb kbVar;
        xua xuaVar = this.l1;
        if (xuaVar == null) {
            return;
        }
        yua yuaVar = this.m1;
        if (yuaVar == null || !yuaVar.o()) {
            fva fvaVar = this.x2;
            if (fvaVar != null && (kbVar = fvaVar.L) != null && !kbVar.f) {
                Typeface typeface = cm.a;
            }
        } else {
            yuaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.W1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + cm.M(48.0f);
        }
        FrameLayout frameLayout2 = this.p1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        xuaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.l2) {
            return;
        }
        boolean z = this.F2;
        uua uuaVar = this.z1;
        uua uuaVar2 = this.A1;
        uua uuaVar3 = z ? uuaVar2 : uuaVar;
        if (uuaVar3.getChildCount() > 0) {
            View childAt = uuaVar3.getChildAt(0);
            for (int i = 0; i < uuaVar3.getChildCount(); i++) {
                if (uuaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = uuaVar3.getChildAt(i);
                }
            }
            lm9 lm9Var = (lm9) uuaVar3.J(childAt);
            int top = childAt.getTop() - cm.M(8.0f);
            int i2 = (top <= 0 || lm9Var == null || lm9Var.b() != 0) ? 0 : top;
            if (top < 0 || lm9Var == null || lm9Var.b() != 0) {
                this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.E2 = childAt.getTop();
                I0(false);
            }
            bn9 bn9Var = this.y1;
            if (bn9Var.getVisibility() == 0) {
                if (bn9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = bn9Var.getChildAt(0);
                for (int i3 = 0; i3 < bn9Var.getChildCount(); i3++) {
                    if (bn9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = bn9Var.getChildAt(i3);
                    }
                }
                lm9 lm9Var2 = (lm9) bn9Var.J(childAt2);
                int top2 = childAt2.getTop() - cm.M(8.0f);
                int i4 = (top2 <= 0 || lm9Var2 == null || lm9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || lm9Var2 == null || lm9Var2.b() != 0) {
                    this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.E2 = childAt2.getTop();
                    I0(false);
                }
                top = cm.X1(bn9Var.getAlpha(), top, top2);
            }
            int i5 = this.j2;
            if (i5 != top) {
                this.k2 = i5;
                float f = top;
                int i6 = (int) (this.n2 + f);
                this.j2 = i6;
                uuaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.n2 + f);
                this.j2 = i7;
                uuaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.n2);
                this.j2 = i8;
                bn9Var.setTopGlowOffset(i8);
                this.k1.setTranslationY(this.j2 + this.n2);
                this.K1.setTranslationY(this.j2 + this.n2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        t3b t3bVar = this.t1;
        if (t3bVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            t3bVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        cu6 cu6Var = this.O1;
        if (cu6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.H1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.l1.getTag();
        yua yuaVar = this.m1;
        if (tag != null && yuaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < cu6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) cu6Var.n(i2)).id;
            long M1 = ep7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = gl3.j(ep7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, cu6Var.m());
        boolean z = i != 0;
        ln3 ln3Var = this.n1;
        ln3Var.g(max, z);
        ln3Var.i(size, j, i != 0);
        M0(true);
        yuaVar.setPadding(0, 0, Math.max(cm.M(84.0f), ln3Var.l()), 0);
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.r;
        if (i == i3) {
            mva mvaVar = this.E1;
            if (mvaVar != null) {
                mvaVar.E();
            }
            v18.f(this.a).n(this, i3);
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        yua yuaVar = this.m1;
        if (yuaVar != null) {
            cm.w1(yuaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        v18.f(this.a).n(this, v18.r);
    }

    @Override // jz0
    public final void k0() {
        try {
            super.k0();
            y95 y95Var = this.J2;
            if (y95Var != null) {
                y95Var.a(j6c.u0(j6c.X5, this.K0));
            }
            az0 az0Var = this.c;
            if (az0Var != null) {
                boolean z = cm.B(j6c.u0(j6c.b5, this.K0)) > 0.721f;
                if (z != this.R2) {
                    this.R2 = z;
                    cm.m3(az0Var, z);
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // jz0, android.app.Dialog
    public final void onBackPressed() {
        if (this.w2 != null) {
            y0();
            return;
        }
        yua yuaVar = this.m1;
        if (yuaVar == null || !yuaVar.e) {
            super.onBackPressed();
        } else {
            yuaVar.m(true);
        }
    }

    public final void x0(boolean z) {
        ky4 ky4Var = this.s2;
        n7 n7Var = ky4Var.r;
        n7 n7Var2 = ky4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        uua uuaVar = this.z1;
        uua uuaVar2 = this.A1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.G2)) {
            this.u2 = true;
            if (this.w2 == null) {
                cm.W3(uuaVar, false, 0.98f, true, true);
                cm.U3(uuaVar2, true);
            }
        } else {
            if (this.w2 == null) {
                cm.W3(uuaVar, true, 0.98f, true, true);
                cm.U3(uuaVar2, false);
            }
            z2 = false;
        }
        if (this.F2 != z2 || z) {
            this.F2 = z2;
            qva qvaVar = this.G1;
            qvaVar.f();
            this.E1.f();
            boolean z3 = this.F2;
            int i = this.E2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((ug6) uuaVar2.getLayoutManager()).g1(0, -uuaVar2.getPaddingTop());
                } else {
                    ((ug6) uuaVar2.getLayoutManager()).g1(0, this.E2 - uuaVar2.getPaddingTop());
                }
                qvaVar.E(n7Var2.getText().toString());
                return;
            }
            tg5 tg5Var = this.B1;
            if (i == Integer.MAX_VALUE) {
                tg5Var.g1(0, 0);
            } else {
                tg5Var.g1(0, 0);
            }
        }
    }

    public final void y0() {
        TLRPC.Dialog dialog = this.w2;
        if (dialog != null) {
            View view = null;
            this.w2 = null;
            byte b = 0;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof xva) && ((xva) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            j7b j7bVar = this.v2;
            if (j7bVar != null) {
                j7bVar.d();
            }
            E0().setVisibility(0);
            ky4 ky4Var = this.s2;
            ky4Var.setVisibility(0);
            n7 n7Var = ky4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                n7Var.requestFocus();
                cm.H3(n7Var);
            }
            int[] iArr = new int[2];
            j7b j7bVar2 = new j7b(new ns4(1000.0f));
            k7b k7bVar = new k7b(0.0f);
            zw1 zw1Var = this.Z1;
            k7bVar.b((zw1Var == null || !zw1Var.b) ? 800.0f : 10.0f);
            k7bVar.a(1.0f);
            j7bVar2.m = k7bVar;
            this.v2 = j7bVar2;
            j7bVar2.b(new mua(this, (xva) view, iArr, b));
            this.v2.a(new ey0(this, (byte) 11));
            this.v2.h();
        }
    }

    @Override // jz0
    public final boolean z() {
        return false;
    }

    public void H0(View view) {
    }

    public void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public tva(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public tva(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, f6c f6cVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, f6cVar);
    }
}
