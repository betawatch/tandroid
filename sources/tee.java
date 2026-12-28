// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tee extends LinearLayout {
    public final int a;
    public final long b;
    public final zt0 c;
    public final sd0 d;
    public final cg0 e;
    public final lq8 f;
    public final vo h;
    public xa7 n;
    public boolean r;
    public boolean s;
    public d8f w;
    public boolean x;
    public float y;

    public tee(int i, long j, wie wieVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        pa1 pa1Var = new pa1((byte) 9, context, this);
        pa1Var.O(av8.d(null, i, j, aje.I.o()));
        zt0 zt0Var = new zt0(context, i, (byte) 2);
        this.c = zt0Var;
        pa1Var.addView(zt0Var, nqh.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        cg0Var.setRoundRadius(nm.M(21.0f));
        pa1Var.addView(cg0Var, nqh.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(pa1Var, nqh.r(-1, -2, 7));
        lq8 lq8Var = new lq8(context, 0, null, wieVar);
        this.f = lq8Var;
        EditTextBoldCursor textView = lq8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        lq8Var.setTextRight(yv7.y1);
        ImageView l = rh4.l(context, R.drawable.menu_delete_old);
        cke.s(l, aje.s6, wieVar, PorterDuff.Mode.SRC_IN);
        lq8Var.addView(l, nqh.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        cxh.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        vo voVar = new vo(context, false, true, false);
        this.h = voVar;
        voVar.n = false;
        voVar.setTypeface(nm.o());
        cke.U(voVar, aje.k7, wieVar);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setGravity(17);
        voVar.setAllowCancel(true);
        voVar.setScaleProperty(0.6f);
        lq8Var.addView(voVar, nqh.d(56, 50.0f, yv7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new h25(this, (byte) 26));
        addView(lq8Var, nqh.r(-1, -2, 7));
        zt0Var.setDelegate(new cj9(this, textView, (byte) 10));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0285 A[EDGE_INSN: B:49:0x0285->B:50:0x0285 BREAK  A[LOOP:0: B:27:0x017b->B:43:0x0255], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final qzc qzcVar, final String str, final boolean z, final boolean z2, boolean z3, final wie wieVar) {
        String str2;
        int i2;
        dz0 dz0Var;
        int i3;
        int i4;
        boolean z4;
        dz0 dz0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        tub O0 = gj7.w1(i6).O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        dz0 h = g59.h(1, wieVar, context, true);
        LinearLayout j2 = g59.j(context, 1);
        h.Q = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        cg0 cg0Var = new cg0(context);
        cg0Var.setImageResource(R.drawable.large_user_tag);
        cg0Var.setBackground(aje.I(nm.M(80.0f), i7));
        j2.addView(cg0Var, nqh.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = aje.A6;
        TextView b = c0i.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(ki6.M0(z5 ? 2131743726 : z ? 2131743734 : 2131743728, null));
        j2.addView(b, nqh.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = c0i.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(nm.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752130;
            } else if (z) {
                i5 = 2131752131;
            } else {
                str2 = "";
            }
            str2 = ki6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                dz0Var = h;
                spannableStringBuilder.setSpan(new at4(aje.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(nm.L2(nm.X2(ki6.a0(null, null, !z5 ? 2131743727 : z ? 2131743735 : 2131743729, n6f.k(qzcVar, true), O0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, nqh.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, nqh.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (true) {
                    byte b3 = 3;
                    if (i4 < i3) {
                        break;
                    }
                    zt0 zt0Var = new zt0(context, i6, b3);
                    zt0Var.setDelegate(new see(i4 == 1, z5));
                    j78 j78Var = new j78(context, zt0Var);
                    j78Var.O(av8.d(null, i6, j, aje.I.o()));
                    j78Var.addView(zt0Var, nqh.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(j78Var, nqh.q(0, -1, 1.0f, yv7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    j78Var.setClipToOutline(true);
                    j78Var.setOutlineProvider(new hk((byte) 20));
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = gj7.w1(i6).C1(qzcVar.id);
                    tL_message.peer_id = gj7.w1(i6).C1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    xa7 xa7Var = new xa7(i6, tL_message, true, false);
                    xa7Var.m2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new qc8(nm.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new qc8(nm.M(160.0f)), 2, 3, 33);
                    xa7Var.v = spannableStringBuilder2;
                    zt0Var.l6 = true;
                    zt0Var.q6 = pe2.T(O0) && O0.megagroup;
                    fna.y();
                    xa7Var.o0(null);
                    fna.x();
                    zt0Var.M3(xa7Var, null, false, false, false);
                    zt0Var.setTranslationX(-nm.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                v61 h2 = emb.h(24, wieVar, context, true);
                z4 = (!pe2.w(25, O0) && (!z || ((!z2 && z3) || n6f.D(qzcVar)))) || (pe2.h(O0) && n6f.D(qzcVar));
                if (!z4 && !pe2.w(25, O0) && !O0.creator && O0.admin_rights == null && !z2) {
                    TextView b4 = c0i.b(context, 12.0f, aje.s6, false, null);
                    g59.p(b4, 1, null, 2131752506);
                    j2.addView(b4, nqh.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(h2, nqh.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    h2.setText(c3b.k2(ki6.M0(2131743337, null)));
                    dz0 dz0Var3 = dz0Var;
                    h2.setOnClickListener(new lde(dz0Var3, zArr, (byte) 3));
                    dz0Var2 = dz0Var3;
                } else {
                    final dz0 dz0Var4 = dz0Var;
                    h2.setText(ki6.M0(n6f.D(qzcVar) ? TextUtils.isEmpty(str) ? 2131743733 : 2131743731 : TextUtils.isEmpty(str) ? 2131743732 : 2131743730, null));
                    dz0Var2 = dz0Var4;
                    h2.setOnClickListener(new View.OnClickListener() { // from class: pee
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            dz0.this.dismiss();
                            tee.c(context, i, j, qzcVar, str, z, z2, wieVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            gj7.g1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                dz0Var2.R0 = true;
                dz0Var2.q0(aje.X5);
                dz0Var2.m(new yn1(zArr, (byte) 8));
                if (gj7.g1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    dz0Var2.show();
                } else {
                    c(context, i, j, qzcVar, str, z, z2, wieVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        dz0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(aje.q1(0.1f, i2));
        spannableStringBuilder.setSpan(new ree(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(nm.L2(nm.X2(ki6.a0(null, null, !z5 ? 2131743727 : z ? 2131743735 : 2131743729, n6f.k(qzcVar, true), O0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, nqh.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, nqh.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (true) {
            byte b32 = 3;
            if (i4 < i3) {
            }
            zt0Var.q6 = pe2.T(O0) && O0.megagroup;
            fna.y();
            xa7Var.o0(null);
            fna.x();
            zt0Var.M3(xa7Var, null, false, false, false);
            zt0Var.setTranslationX(-nm.M(140.0f));
            i4++;
            i6 = i;
            z5 = z2;
        }
        v61 h22 = emb.h(24, wieVar, context, true);
        if (pe2.w(25, O0)) {
        }
        if (!z4) {
            TextView b42 = c0i.b(context, 12.0f, aje.s6, false, null);
            g59.p(b42, 1, null, 2131752506);
            j2.addView(b42, nqh.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(h22, nqh.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        dz0Var2.R0 = true;
        dz0Var2.q0(aje.X5);
        dz0Var2.m(new yn1(zArr2, (byte) 8));
        if (gj7.g1().getInt("showchattagsinfo", 3) <= 0) {
        }
        dz0Var2.show();
    }

    public static void c(Context context, int i, long j, qzc qzcVar, String str, final boolean z, boolean z2, wie wieVar) {
        gj7 w1 = gj7.w1(i);
        w1.O0(Long.valueOf(-j));
        dz0 h = g59.h(1, wieVar, context, true);
        LinearLayout j2 = g59.j(context, 1);
        h.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = aje.A6;
        TextView b = c0i.b(context, 20.0f, i2, true, null);
        b.setText(ki6.M0(2131748266, null));
        linearLayout.addView(b, nqh.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        cke.s(imageView, i2, wieVar, PorterDuff.Mode.SRC_IN);
        int i3 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i3, wieVar), 1, nm.M(18.0f));
        yje M = cke.M(i3);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M, wieVar);
        linearLayout.addView(imageView, nqh.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, nqh.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final v61 h2 = emb.h(24, wieVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        h2.setText(ki6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748271 : z3 ? 2131748272 : 2131748273, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        tee teeVar = new tee(i, j, wieVar, context);
        teeVar.setClipToOutline(true);
        teeVar.setOutlineProvider(new hk((byte) 21));
        cke.h(aje.X5, wieVar, teeVar);
        teeVar.a(qzcVar, str, z, z2, new d8f() { // from class: oee
            @Override // d8f
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                h2.i(ki6.M0((isEmpty && !z && z5) ? 2131748271 : z5 ? 2131748272 : 2131748273, null), true, true);
            }
        });
        j2.addView(teeVar, nqh.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        jge jgeVar = new jge(22, wieVar, context);
        jgeVar.setText(n6f.D(qzcVar) ? ki6.M0(2131748268, null) : ki6.a0(null, null, 2131748267, n6f.r(qzcVar)));
        j2.addView(jgeVar, nqh.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(h2, nqh.t(-1, 48, 7, 14, 19, 14, 12));
        h.R0 = true;
        h.q0(aje.U6);
        h2.setOnClickListener(new sh1(h2, teeVar, w1, j, qzcVar, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, wieVar));
        imageView.setOnClickListener(new ki(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = teeVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(qzc qzcVar, String str, boolean z, boolean z2, d8f d8fVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = gj7.w1(i).C1(qzcVar.id);
        gj7 w1 = gj7.w1(i);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        xa7 xa7Var = new xa7(i, tL_message, true, false);
        this.n = xa7Var;
        xa7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = nm.q;
        spannableStringBuilder.setSpan(new qc8((int) Math.min(point.x * 0.5f, nm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new qc8((int) Math.min(point.x * 0.44f, nm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
        boolean z3 = O0 != null;
        zt0 zt0Var = this.c;
        zt0Var.l6 = z3;
        zt0Var.q6 = pe2.T(O0) && O0.megagroup;
        fna.y();
        this.n.o0(null);
        fna.x();
        zt0Var.M3(this.n, null, false, false, false);
        sd0 sd0Var = this.d;
        sd0Var.p(qzcVar);
        this.e.g(qzcVar, sd0Var);
        this.w = d8fVar;
        this.x = true;
        this.f.o(str, ki6.M0((!TextUtils.isEmpty(str) || z) ? 2131748269 : 2131748270, null), false);
        this.x = false;
    }
}
