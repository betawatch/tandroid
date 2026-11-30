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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pnb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final trb c;
    public final gma d;
    public final rb0 e;
    public final de0 f;
    public final kl8 h;
    public final in n;
    public a77 r;
    public boolean s;
    public boolean w;
    public ngc x;
    public boolean y;

    public pnb(int i, long j, trb trbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = trbVar;
        setOrientation(1);
        y81 y81Var = new y81((byte) 9, context, this);
        y81Var.U(zp8.d(null, i, j, xrb.I.o()));
        gma gmaVar = new gma(context, i);
        this.d = gmaVar;
        y81Var.addView(gmaVar, rwe.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new rb0((trb) null);
        de0 de0Var = new de0(context);
        this.f = de0Var;
        de0Var.setRoundRadius(hl.M(21.0f));
        y81Var.addView(de0Var, rwe.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(y81Var, rwe.r(-1, -2, 7));
        kl8 kl8Var = new kl8(context, 0, null, trbVar);
        this.h = kl8Var;
        EditTextBoldCursor textView = kl8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        kl8Var.setTextRight(lq7.y1);
        ImageView k = se4.k(context, R.drawable.menu_delete_old);
        vsb.s(k, xrb.y6, trbVar, PorterDuff.Mode.SRC_IN);
        kl8Var.addView(k, rwe.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        c3f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        in inVar = new in(context, false, true, false);
        this.n = inVar;
        inVar.n = false;
        inVar.setTypeface(hl.o());
        vsb.U(inVar, xrb.q7, trbVar);
        inVar.setTextSize(hl.M(14.0f));
        inVar.setGravity(17);
        inVar.setAllowCancel(true);
        inVar.setScaleProperty(0.6f);
        kl8Var.addView(inVar, rwe.d(56, 50.0f, lq7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new xj6(this, (byte) 17));
        addView(kl8Var, rwe.r(-1, -2, 7));
        gmaVar.setDelegate(new ao4(this, textView, false, (byte) 28));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final trb trbVar) {
        String str2;
        int i2;
        nx0 nx0Var;
        int i3;
        int i4;
        boolean z4;
        nx0 nx0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        trb trbVar2 = trbVar;
        TLRPC.Chat M0 = ef7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        nx0 h = jl9.h(1, trbVar2, context, true);
        LinearLayout i7 = jl9.i(context, 1);
        h.O = i7;
        int i8 = z5 ? -6988581 : z ? -12539616 : -6905171;
        de0 de0Var = new de0(context);
        de0Var.setImageResource(R.drawable.large_user_tag);
        de0Var.setBackground(xrb.K(hl.M(80.0f), i8));
        i7.addView(de0Var, rwe.t(80, 80, 49, 0, 18, 0, 0));
        int i9 = xrb.G6;
        TextView b = r4f.b(context, 20.0f, i9, true, null);
        b.setGravity(17);
        b.setText(xd6.M0(z5 ? 2131743922 : z ? 2131743930 : 2131743924, null));
        i7.addView(b, rwe.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = r4f.b(context, 14.0f, i9, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(hl.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752164;
            } else if (z) {
                i5 = 2131752165;
            } else {
                str2 = "";
            }
            str2 = xd6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                nx0Var = h;
                spannableStringBuilder.setSpan(new kp4(xrb.ee, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(hl.H2(hl.T2(xd6.a0(null, null, !z5 ? 2131743923 : z ? 2131743931 : 2131743925, jfc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                i7.addView(b2, rwe.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                i7.addView(linearLayout, rwe.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    mnb mnbVar = new mnb(context, i6);
                    mnbVar.setDelegate(new nnb(i4 == 1, z5));
                    onb onbVar = new onb(context, trbVar2, mnbVar);
                    onbVar.U(zp8.d(null, i6, j, xrb.I.o()));
                    onbVar.addView(mnbVar, rwe.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(onbVar, rwe.q(0, -1, 1.0f, lq7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    onbVar.setClipToOutline(true);
                    onbVar.setOutlineProvider(new jnb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = ef7.s1(i6).y1(user.id);
                    tL_message.peer_id = ef7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    a77 a77Var = new a77(i6, tL_message, true, false);
                    a77Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new k78(hl.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new k78(hl.M(160.0f)), 2, 3, 33);
                    a77Var.v = spannableStringBuilder2;
                    mnbVar.f6 = true;
                    mnbVar.k6 = gd2.T(M0) && M0.megagroup;
                    a77Var.n0(null);
                    mnbVar.z3(a77Var, null, false, false, false, false);
                    mnbVar.setTranslationX(-hl.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                    trbVar2 = trbVar;
                }
                d51 i10 = irb.i(24, trbVar, context, true);
                z4 = (!gd2.w(25, M0) && (!z || ((!z2 && z3) || jfc.D(user)))) || (gd2.h(M0) && jfc.D(user));
                if (!z4 && !gd2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = r4f.b(context, 12.0f, xrb.y6, false, null);
                    jl9.p(b3, 1, null, 2131752536);
                    i7.addView(b3, rwe.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                i7.addView(i10, rwe.t(-1, 48, 7, 16, 16, 16, 16));
                byte b4 = 1;
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i10.setText(sya.l2(xd6.M0(2131743535, null)));
                    nx0 nx0Var3 = nx0Var;
                    i10.setOnClickListener(new anb(nx0Var3, zArr, b4));
                    nx0Var2 = nx0Var3;
                } else {
                    final nx0 nx0Var4 = nx0Var;
                    i10.setText(xd6.M0(jfc.D(user) ? TextUtils.isEmpty(str) ? 2131743929 : 2131743927 : TextUtils.isEmpty(str) ? 2131743928 : 2131743926, null));
                    nx0Var2 = nx0Var4;
                    i10.setOnClickListener(new View.OnClickListener() { // from class: hnb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            nx0.this.dismiss();
                            pnb.c(context, i, j, user, str, z, z2, trbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            ef7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                nx0Var2.Q0 = true;
                nx0Var2.u0(xrb.d6);
                nx0Var2.n(new qm1(zArr, (byte) 8));
                if (ef7.e1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    nx0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, trbVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        nx0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(xrb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new lnb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(hl.H2(hl.T2(xd6.a0(null, null, !z5 ? 2131743923 : z ? 2131743931 : 2131743925, jfc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        i7.addView(b2, rwe.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        i7.addView(linearLayout2, rwe.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        d51 i102 = irb.i(24, trbVar, context, true);
        if (gd2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = r4f.b(context, 12.0f, xrb.y6, false, null);
            jl9.p(b32, 1, null, 2131752536);
            i7.addView(b32, rwe.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        i7.addView(i102, rwe.t(-1, 48, 7, 16, 16, 16, 16));
        byte b42 = 1;
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        nx0Var2.Q0 = true;
        nx0Var2.u0(xrb.d6);
        nx0Var2.n(new qm1(zArr2, (byte) 8));
        if (ef7.e1().getInt("showchattagsinfo", 3) <= 0) {
        }
        nx0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, trb trbVar) {
        ef7 s1 = ef7.s1(i);
        s1.M0(Long.valueOf(-j));
        nx0 h = jl9.h(1, trbVar, context, true);
        LinearLayout i2 = jl9.i(context, 1);
        h.O = i2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = xrb.G6;
        TextView b = r4f.b(context, 20.0f, i3, true, null);
        b.setText(xd6.M0(2131748373, null));
        linearLayout.addView(b, rwe.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        vsb.s(imageView, i3, trbVar, PorterDuff.Mode.SRC_IN);
        int i4 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i4, trbVar), 1, hl.M(18.0f));
        rsb M = vsb.M(i4);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M, trbVar);
        linearLayout.addView(imageView, rwe.t(32, 32, 21, 0, 0, 10, 0));
        i2.addView(linearLayout, rwe.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final d51 i5 = irb.i(24, trbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i5.setText(xd6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748378 : z3 ? 2131748379 : 2131748380, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        pnb pnbVar = new pnb(i, j, trbVar, context);
        pnbVar.setClipToOutline(true);
        pnbVar.setOutlineProvider(new knb());
        vsb.h(xrb.d6, trbVar, pnbVar);
        pnbVar.a(user, str, z, z2, new ngc() { // from class: gnb
            @Override // ngc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i5.i(xd6.M0((isEmpty && !z && z5) ? 2131748378 : z5 ? 2131748379 : 2131748380, null), true, true);
            }
        });
        i2.addView(pnbVar, rwe.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        fpb fpbVar = new fpb(22, trbVar, context);
        fpbVar.setText(jfc.D(user) ? xd6.M0(2131748375, null) : xd6.a0(null, null, 2131748374, jfc.r(user)));
        i2.addView(fpbVar, rwe.t(-1, -2, 7, 0, 0, 0, 0));
        i2.addView(i5, rwe.t(-1, 48, 7, 14, 19, 14, 12));
        h.Q0 = true;
        h.u0(xrb.a7);
        i5.setOnClickListener(new bg1(i5, pnbVar, s1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, trbVar));
        imageView.setOnClickListener(new rg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = pnbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, ngc ngcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = ef7.s1(i).y1(user.id);
        ef7 s1 = ef7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        a77 a77Var = new a77(i, tL_message, true, false);
        this.r = a77Var;
        a77Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = hl.q;
        spannableStringBuilder.setSpan(new k78((int) Math.min(point.x * 0.5f, hl.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new k78((int) Math.min(point.x * 0.44f, hl.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        gma gmaVar = this.d;
        gmaVar.f6 = z3;
        gmaVar.k6 = gd2.T(M0) && M0.megagroup;
        this.r.n0(null);
        gmaVar.z3(this.r, null, false, false, false, false);
        rb0 rb0Var = this.e;
        rb0Var.q(user);
        this.f.g(user, rb0Var);
        this.x = ngcVar;
        this.y = true;
        this.h.o(str, xd6.M0((!TextUtils.isEmpty(str) || z) ? 2131748376 : 2131748377, null), false);
        this.y = false;
    }
}
