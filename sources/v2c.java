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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v2c extends LinearLayout {
    public final int a;
    public final long b;
    public final i0b c;
    public final le0 d;
    public final yg0 e;
    public final ay8 f;
    public final kp h;
    public qh7 n;
    public boolean r;
    public boolean s;
    public cxc w;
    public boolean x;
    public float y;

    public v2c(int i, long j, z6c z6cVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        yb1 yb1Var = new yb1((byte) 9, context, this);
        yb1Var.O(s29.d(null, i, j, d7c.I.o()));
        i0b i0bVar = new i0b(context, i);
        this.c = i0bVar;
        yb1Var.addView(i0bVar, eff.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        yg0Var.setRoundRadius(cn.M(21.0f));
        yb1Var.addView(yg0Var, eff.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(yb1Var, eff.r(-1, -2, 7));
        ay8 ay8Var = new ay8(context, 0, null, z6cVar);
        this.f = ay8Var;
        EditTextBoldCursor textView = ay8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        ay8Var.setTextRight(v28.y1);
        ImageView l = pl4.l(context, R.drawable.menu_delete_old);
        f8c.s(l, d7c.s6, z6cVar, PorterDuff.Mode.SRC_IN);
        ay8Var.addView(l, eff.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        slf.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        kp kpVar = new kp(context, false, true, false);
        this.h = kpVar;
        kpVar.n = false;
        kpVar.setTypeface(cn.o());
        f8c.U(kpVar, d7c.k7, z6cVar);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setGravity(17);
        kpVar.setAllowCancel(true);
        kpVar.setScaleProperty(0.6f);
        ay8Var.addView(kpVar, eff.d(56, 50.0f, v28.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new ms6(this, (byte) 20));
        addView(ay8Var, eff.r(-1, -2, 7));
        i0bVar.setDelegate(new f5b(this, textView, false, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final z6c z6cVar) {
        String str2;
        int i2;
        h01 h01Var;
        int i3;
        int i4;
        boolean z4;
        h01 h01Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        TLRPC.Chat O0 = cq7.w1(i6).O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        h01 h = hd9.h(1, z6cVar, context, true);
        LinearLayout j2 = hd9.j(context, 1);
        h.Q = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        yg0 yg0Var = new yg0(context);
        yg0Var.setImageResource(R.drawable.large_user_tag);
        yg0Var.setBackground(d7c.I(cn.M(80.0f), i7));
        j2.addView(yg0Var, eff.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = d7c.A6;
        TextView b = eof.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(uo6.M0(z5 ? 2131743726 : z ? 2131743734 : 2131743728, null));
        j2.addView(b, eff.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = eof.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(cn.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752130;
            } else if (z) {
                i5 = 2131752131;
            } else {
                str2 = "";
            }
            str2 = uo6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                h01Var = h;
                spannableStringBuilder.setSpan(new dx4(d7c.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(cn.K2(cn.W2(uo6.a0(null, null, !z5 ? 2131743727 : z ? 2131743735 : 2131743729, lvc.k(user, true), O0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, eff.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, eff.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    s2c s2cVar = new s2c(context, i6);
                    s2cVar.setDelegate(new t2c(i4 == 1, z5));
                    u2c u2cVar = new u2c(context, s2cVar);
                    u2cVar.O(s29.d(null, i6, j, d7c.I.o()));
                    u2cVar.addView(s2cVar, eff.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(u2cVar, eff.q(0, -1, 1.0f, v28.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    u2cVar.setClipToOutline(true);
                    u2cVar.setOutlineProvider(new p2c());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = cq7.w1(i6).C1(user.id);
                    tL_message.peer_id = cq7.w1(i6).C1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    qh7 qh7Var = new qh7(i6, tL_message, true, false);
                    qh7Var.m2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new zj8(cn.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new zj8(cn.M(160.0f)), 2, 3, 33);
                    qh7Var.v = spannableStringBuilder2;
                    s2cVar.l6 = true;
                    s2cVar.q6 = fh2.T(O0) && O0.megagroup;
                    xwa.y();
                    qh7Var.o0(null);
                    xwa.x();
                    s2cVar.L3(qh7Var, null, false, false, false);
                    s2cVar.setTranslationX(-cn.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                d81 g = bxb.g(24, z6cVar, context, true);
                z4 = (!fh2.w(25, O0) && (!z || ((!z2 && z3) || lvc.D(user)))) || (fh2.h(O0) && lvc.D(user));
                if (!z4 && !fh2.w(25, O0) && !O0.creator && O0.admin_rights == null && !z2) {
                    TextView b3 = eof.b(context, 12.0f, d7c.s6, false, null);
                    hd9.p(b3, 1, null, 2131752506);
                    j2.addView(b3, eff.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(g, eff.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    g.setText(ndb.k2(uo6.M0(2131743337, null)));
                    h01 h01Var3 = h01Var;
                    g.setOnClickListener(new i1c(h01Var3, zArr, (byte) 3));
                    h01Var2 = h01Var3;
                } else {
                    final h01 h01Var4 = h01Var;
                    g.setText(uo6.M0(lvc.D(user) ? TextUtils.isEmpty(str) ? 2131743733 : 2131743731 : TextUtils.isEmpty(str) ? 2131743732 : 2131743730, null));
                    h01Var2 = h01Var4;
                    g.setOnClickListener(new View.OnClickListener() { // from class: n2c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            h01.this.dismiss();
                            v2c.c(context, i, j, user, str, z, z2, z6cVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            cq7.g1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                h01Var2.R0 = true;
                h01Var2.p0(d7c.X5);
                h01Var2.m(new np1(zArr, (byte) 8));
                if (cq7.g1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    h01Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, z6cVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        h01Var = h;
        Paint paint = new Paint(1);
        paint.setColor(d7c.q1(0.1f, i2));
        spannableStringBuilder.setSpan(new r2c(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(cn.K2(cn.W2(uo6.a0(null, null, !z5 ? 2131743727 : z ? 2131743735 : 2131743729, lvc.k(user, true), O0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, eff.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, eff.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        d81 g2 = bxb.g(24, z6cVar, context, true);
        if (fh2.w(25, O0)) {
        }
        if (!z4) {
            TextView b32 = eof.b(context, 12.0f, d7c.s6, false, null);
            hd9.p(b32, 1, null, 2131752506);
            j2.addView(b32, eff.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(g2, eff.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        h01Var2.R0 = true;
        h01Var2.p0(d7c.X5);
        h01Var2.m(new np1(zArr2, (byte) 8));
        if (cq7.g1().getInt("showchattagsinfo", 3) <= 0) {
        }
        h01Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, z6c z6cVar) {
        cq7 w1 = cq7.w1(i);
        w1.O0(Long.valueOf(-j));
        h01 h = hd9.h(1, z6cVar, context, true);
        LinearLayout j2 = hd9.j(context, 1);
        h.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = d7c.A6;
        TextView b = eof.b(context, 20.0f, i2, true, null);
        b.setText(uo6.M0(2131748266, null));
        linearLayout.addView(b, eff.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.SRC_IN);
        int i3 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i3, z6cVar), 1, cn.M(18.0f));
        b8c M = f8c.M(i3);
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, M, z6cVar);
        linearLayout.addView(imageView, eff.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, eff.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final d81 g = bxb.g(24, z6cVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        g.setText(uo6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748271 : z3 ? 2131748272 : 2131748273, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        v2c v2cVar = new v2c(i, j, z6cVar, context);
        v2cVar.setClipToOutline(true);
        v2cVar.setOutlineProvider(new q2c());
        f8c.h(d7c.X5, z6cVar, v2cVar);
        v2cVar.a(user, str, z, z2, new cxc() { // from class: m2c
            @Override // cxc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                g.i(uo6.M0((isEmpty && !z && z5) ? 2131748271 : z5 ? 2131748272 : 2131748273, null), true, true);
            }
        });
        j2.addView(v2cVar, eff.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        m4c m4cVar = new m4c(22, z6cVar, context);
        m4cVar.setText(lvc.D(user) ? uo6.M0(2131748268, null) : uo6.a0(null, null, 2131748267, lvc.r(user)));
        j2.addView(m4cVar, eff.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(g, eff.t(-1, 48, 7, 14, 19, 14, 12));
        h.R0 = true;
        h.p0(d7c.U6);
        g.setOnClickListener(new bj1(g, v2cVar, w1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, z6cVar));
        imageView.setOnClickListener(new mi(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = v2cVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, cxc cxcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = cq7.w1(i).C1(user.id);
        cq7 w1 = cq7.w1(i);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        qh7 qh7Var = new qh7(i, tL_message, true, false);
        this.n = qh7Var;
        qh7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = cn.q;
        spannableStringBuilder.setSpan(new zj8((int) Math.min(point.x * 0.5f, cn.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new zj8((int) Math.min(point.x * 0.44f, cn.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
        boolean z3 = O0 != null;
        i0b i0bVar = this.c;
        i0bVar.l6 = z3;
        i0bVar.q6 = fh2.T(O0) && O0.megagroup;
        xwa.y();
        this.n.o0(null);
        xwa.x();
        i0bVar.L3(this.n, null, false, false, false);
        le0 le0Var = this.d;
        le0Var.q(user);
        this.e.g(user, le0Var);
        this.w = cxcVar;
        this.x = true;
        this.f.o(str, uo6.M0((!TextUtils.isEmpty(str) || z) ? 2131748269 : 2131748270, null), false);
        this.x = false;
    }
}
