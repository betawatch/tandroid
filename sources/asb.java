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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class asb extends LinearLayout {
    public final int a;
    public final long b;
    public final mqa c;
    public final zc0 d;
    public final lf0 e;
    public final qp8 f;
    public final io h;
    public ca7 n;
    public boolean r;
    public boolean s;
    public xkc w;
    public boolean x;
    public float y;

    public asb(int i, long j, ewb ewbVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ha1 ha1Var = new ha1((byte) 9, context, this);
        ha1Var.P(gu8.d(null, i, j, jwb.I.o()));
        mqa mqaVar = new mqa(context, i);
        this.c = mqaVar;
        ha1Var.addView(mqaVar, b1f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        lf0Var.setRoundRadius(am.M(21.0f));
        ha1Var.addView(lf0Var, b1f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ha1Var, b1f.r(-1, -2, 7));
        qp8 qp8Var = new qp8(context, 0, null, ewbVar);
        this.f = qp8Var;
        EditTextBoldCursor textView = qp8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        qp8Var.setTextRight(ru7.y1);
        ImageView k = ah4.k(context, R.drawable.menu_delete_old);
        hxb.s(k, jwb.y6, ewbVar, PorterDuff.Mode.SRC_IN);
        qp8Var.addView(k, b1f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        n7f.a(k);
        byte b = 3;
        k.setOnClickListener(new k(textView, b));
        io ioVar = new io(context, false, true, false);
        this.h = ioVar;
        ioVar.n = false;
        ioVar.setTypeface(am.o());
        hxb.U(ioVar, jwb.q7, ewbVar);
        ioVar.setTextSize(am.M(14.0f));
        ioVar.setGravity(17);
        ioVar.setAllowCancel(true);
        ioVar.setScaleProperty(0.6f);
        qp8Var.addView(ioVar, b1f.d(56, 50.0f, ru7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new rl6(this, (byte) 19));
        addView(qp8Var, b1f.r(-1, -2, 7));
        mqaVar.setDelegate(new sxa(this, textView, false, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final ewb ewbVar) {
        String str2;
        int i2;
        vy0 vy0Var;
        int i3;
        int i4;
        boolean z4;
        vy0 vy0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        TLRPC.Chat M0 = li7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        vy0 h = gp9.h(1, ewbVar, context, true);
        LinearLayout j2 = gp9.j(context, 1);
        h.N = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        lf0 lf0Var = new lf0(context);
        lf0Var.setImageResource(R.drawable.large_user_tag);
        lf0Var.setBackground(jwb.K(am.M(80.0f), i7));
        j2.addView(lf0Var, b1f.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = jwb.G6;
        TextView b = e9f.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(jh6.M0(z5 ? 2131743849 : z ? 2131743857 : 2131743851, null));
        j2.addView(b, b1f.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = e9f.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(am.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752166;
            } else if (z) {
                i5 = 2131752167;
            } else {
                str2 = "";
            }
            str2 = jh6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                vy0Var = h;
                spannableStringBuilder.setSpan(new pr4(jwb.ee, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(am.J2(am.V2(jh6.a0(null, null, !z5 ? 2131743850 : z ? 2131743858 : 2131743852, rjc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, b1f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, b1f.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    xrb xrbVar = new xrb(context, i6);
                    xrbVar.setDelegate(new yrb(i4 == 1, z5));
                    zrb zrbVar = new zrb(context, xrbVar);
                    zrbVar.P(gu8.d(null, i6, j, jwb.I.o()));
                    zrbVar.addView(xrbVar, b1f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(zrbVar, b1f.q(0, -1, 1.0f, ru7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    zrbVar.setClipToOutline(true);
                    zrbVar.setOutlineProvider(new urb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = li7.s1(i6).y1(user.id);
                    tL_message.peer_id = li7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    ca7 ca7Var = new ca7(i6, tL_message, true, false);
                    ca7Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new pb8(am.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new pb8(am.M(160.0f)), 2, 3, 33);
                    ca7Var.v = spannableStringBuilder2;
                    xrbVar.h6 = true;
                    xrbVar.m6 = ve2.T(M0) && M0.megagroup;
                    ca7Var.n0(null);
                    xrbVar.A3(ca7Var, null, false, false, false, false);
                    xrbVar.setTranslationX(-am.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                l61 i9 = gwb.i(24, ewbVar, context, true);
                z4 = (!ve2.w(25, M0) && (!z || ((!z2 && z3) || rjc.D(user)))) || (ve2.h(M0) && rjc.D(user));
                if (!z4 && !ve2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = e9f.b(context, 12.0f, jwb.y6, false, null);
                    gp9.q(b3, 1, null, 2131752538);
                    j2.addView(b3, b1f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(i9, b1f.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i9.setText(d3b.h2(jh6.M0(2131743462, null)));
                    vy0 vy0Var3 = vy0Var;
                    i9.setOnClickListener(new tib(vy0Var3, zArr, (byte) 4));
                    vy0Var2 = vy0Var3;
                } else {
                    final vy0 vy0Var4 = vy0Var;
                    i9.setText(jh6.M0(rjc.D(user) ? TextUtils.isEmpty(str) ? 2131743856 : 2131743854 : TextUtils.isEmpty(str) ? 2131743855 : 2131743853, null));
                    vy0Var2 = vy0Var4;
                    i9.setOnClickListener(new View.OnClickListener() { // from class: srb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            vy0.this.dismiss();
                            asb.c(context, i, j, user, str, z, z2, ewbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            li7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                vy0Var2.O0 = true;
                vy0Var2.p0(jwb.d6);
                vy0Var2.n(new xn1(zArr, (byte) 8));
                if (li7.e1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    vy0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, ewbVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        vy0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(jwb.r1(0.1f, i2));
        spannableStringBuilder.setSpan(new wrb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(am.J2(am.V2(jh6.a0(null, null, !z5 ? 2131743850 : z ? 2131743858 : 2131743852, rjc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, b1f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, b1f.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        l61 i92 = gwb.i(24, ewbVar, context, true);
        if (ve2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = e9f.b(context, 12.0f, jwb.y6, false, null);
            gp9.q(b32, 1, null, 2131752538);
            j2.addView(b32, b1f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(i92, b1f.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        vy0Var2.O0 = true;
        vy0Var2.p0(jwb.d6);
        vy0Var2.n(new xn1(zArr2, (byte) 8));
        if (li7.e1().getInt("showchattagsinfo", 3) <= 0) {
        }
        vy0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, ewb ewbVar) {
        li7 s1 = li7.s1(i);
        s1.M0(Long.valueOf(-j));
        vy0 h = gp9.h(1, ewbVar, context, true);
        LinearLayout j2 = gp9.j(context, 1);
        h.N = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = jwb.G6;
        TextView b = e9f.b(context, 20.0f, i2, true, null);
        b.setText(jh6.M0(2131748354, null));
        linearLayout.addView(b, b1f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        hxb.s(imageView, i2, ewbVar, PorterDuff.Mode.SRC_IN);
        int i3 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i3, ewbVar), 1, am.M(18.0f));
        dxb M = hxb.M(i3);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M, ewbVar);
        linearLayout.addView(imageView, b1f.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, b1f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final l61 i4 = gwb.i(24, ewbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i4.setText(jh6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748359 : z3 ? 2131748360 : 2131748361, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        asb asbVar = new asb(i, j, ewbVar, context);
        asbVar.setClipToOutline(true);
        asbVar.setOutlineProvider(new vrb());
        hxb.h(jwb.d6, ewbVar, asbVar);
        asbVar.a(user, str, z, z2, new xkc() { // from class: rrb
            @Override // xkc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i4.i(jh6.M0((isEmpty && !z && z5) ? 2131748359 : z5 ? 2131748360 : 2131748361, null), true, true);
            }
        });
        j2.addView(asbVar, b1f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        rtb rtbVar = new rtb(22, ewbVar, context);
        rtbVar.setText(rjc.D(user) ? jh6.M0(2131748356, null) : jh6.a0(null, null, 2131748355, rjc.r(user)));
        j2.addView(rtbVar, b1f.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i4, b1f.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(jwb.a7);
        i4.setOnClickListener(new ih1(i4, asbVar, s1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, ewbVar));
        imageView.setOnClickListener(new kh(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = asbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, xkc xkcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = li7.s1(i).y1(user.id);
        li7 s1 = li7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        ca7 ca7Var = new ca7(i, tL_message, true, false);
        this.n = ca7Var;
        ca7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = am.q;
        spannableStringBuilder.setSpan(new pb8((int) Math.min(point.x * 0.5f, am.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new pb8((int) Math.min(point.x * 0.44f, am.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        mqa mqaVar = this.c;
        mqaVar.h6 = z3;
        mqaVar.m6 = ve2.T(M0) && M0.megagroup;
        this.n.n0(null);
        mqaVar.A3(this.n, null, false, false, false, false);
        zc0 zc0Var = this.d;
        zc0Var.q(user);
        this.e.g(user, zc0Var);
        this.w = xkcVar;
        this.x = true;
        this.f.o(str, jh6.M0((!TextUtils.isEmpty(str) || z) ? 2131748357 : 2131748358, null), false);
        this.x = false;
    }
}
