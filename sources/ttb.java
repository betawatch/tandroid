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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ttb extends LinearLayout {
    public final int a;
    public final long b;
    public final yra c;
    public final ad0 d;
    public final mf0 e;
    public final tq8 f;
    public final jo h;
    public ab7 n;
    public boolean r;
    public boolean s;
    public xmc w;
    public boolean x;
    public float y;

    public ttb(int i, long j, yxb yxbVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ka1 ka1Var = new ka1((byte) 9, context, this);
        ka1Var.P(jv8.d(null, i, j, cyb.I.o()));
        yra yraVar = new yra(context, i);
        this.c = yraVar;
        ka1Var.addView(yraVar, h3f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new ad0((yxb) null);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        ka1Var.addView(mf0Var, h3f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ka1Var, h3f.r(-1, -2, 7));
        tq8 tq8Var = new tq8(context, 0, null, yxbVar);
        this.f = tq8Var;
        EditTextBoldCursor textView = tq8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        tq8Var.setTextRight(rv7.y1);
        ImageView k = io4.k(context, R.drawable.menu_delete_old);
        ezb.s(k, cyb.s6, yxbVar, PorterDuff.Mode.SRC_IN);
        tq8Var.addView(k, h3f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        r9f.a(k);
        byte b = 3;
        k.setOnClickListener(new k(textView, b));
        jo joVar = new jo(context, false, true, false);
        this.h = joVar;
        joVar.n = false;
        joVar.setTypeface(bm.o());
        ezb.U(joVar, cyb.k7, yxbVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(17);
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        tq8Var.addView(joVar, h3f.d(56, 50.0f, rv7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new pm6(this, (byte) 19));
        addView(tq8Var, h3f.r(-1, -2, 7));
        yraVar.setDelegate(new eza(this, textView, false, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final yxb yxbVar) {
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
        TLRPC.Chat M0 = lj7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        vy0 g = ps9.g(1, yxbVar, context, true);
        LinearLayout i7 = ps9.i(context, 1);
        g.N = i7;
        int i8 = z5 ? -6988581 : z ? -12539616 : -6905171;
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageResource(R.drawable.large_user_tag);
        mf0Var.setBackground(cyb.H(bm.M(80.0f), i8));
        i7.addView(mf0Var, h3f.t(80, 80, 49, 0, 18, 0, 0));
        int i9 = cyb.A6;
        TextView b = kbf.b(context, 20.0f, i9, true, null);
        b.setGravity(17);
        b.setText(hi6.M0(z5 ? 2131743833 : z ? 2131743841 : 2131743835, null));
        i7.addView(b, h3f.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = kbf.b(context, 14.0f, i9, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(bm.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752166;
            } else if (z) {
                i5 = 2131752167;
            } else {
                str2 = "";
            }
            str2 = hi6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                vy0Var = g;
                spannableStringBuilder.setSpan(new es4(cyb.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(bm.J2(bm.V2(hi6.a0(null, null, !z5 ? 2131743834 : z ? 2131743842 : 2131743836, rlc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                i7.addView(b2, h3f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                i7.addView(linearLayout, h3f.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    qtb qtbVar = new qtb(context, i6);
                    qtbVar.setDelegate(new rtb(i4 == 1, z5));
                    stb stbVar = new stb(context, qtbVar);
                    stbVar.P(jv8.d(null, i6, j, cyb.I.o()));
                    stbVar.addView(qtbVar, h3f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(stbVar, h3f.q(0, -1, 1.0f, rv7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    stbVar.setClipToOutline(true);
                    stbVar.setOutlineProvider(new ntb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = lj7.s1(i6).y1(user.id);
                    tL_message.peer_id = lj7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    ab7 ab7Var = new ab7(i6, tL_message, true, false);
                    ab7Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new uc8(bm.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new uc8(bm.M(160.0f)), 2, 3, 33);
                    ab7Var.v = spannableStringBuilder2;
                    qtbVar.i6 = true;
                    qtbVar.n6 = bf2.T(M0) && M0.megagroup;
                    ab7Var.n0(null);
                    qtbVar.B3(ab7Var, null, false, false, false, false);
                    qtbVar.setTranslationX(-bm.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                o61 i10 = j4c.i(24, yxbVar, context, true);
                z4 = (!bf2.w(25, M0) && (!z || ((!z2 && z3) || rlc.D(user)))) || (bf2.h(M0) && rlc.D(user));
                if (!z4 && !bf2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = kbf.b(context, 12.0f, cyb.s6, false, null);
                    ps9.p(b3, 1, null, 2131752538);
                    i7.addView(b3, h3f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                i7.addView(i10, h3f.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i10.setText(s4b.g2(hi6.M0(2131743446, null)));
                    vy0 vy0Var3 = vy0Var;
                    i10.setOnClickListener(new fsb(vy0Var3, zArr, (byte) 3));
                    vy0Var2 = vy0Var3;
                } else {
                    final vy0 vy0Var4 = vy0Var;
                    i10.setText(hi6.M0(rlc.D(user) ? TextUtils.isEmpty(str) ? 2131743840 : 2131743838 : TextUtils.isEmpty(str) ? 2131743839 : 2131743837, null));
                    vy0Var2 = vy0Var4;
                    i10.setOnClickListener(new View.OnClickListener() { // from class: ltb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            vy0.this.dismiss();
                            ttb.c(context, i, j, user, str, z, z2, yxbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            lj7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                vy0Var2.O0 = true;
                vy0Var2.p0(cyb.X5);
                vy0Var2.n(new wn1(zArr, (byte) 8));
                if (lj7.e1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    vy0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, yxbVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        vy0Var = g;
        Paint paint = new Paint(1);
        paint.setColor(cyb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new ptb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(bm.J2(bm.V2(hi6.a0(null, null, !z5 ? 2131743834 : z ? 2131743842 : 2131743836, rlc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        i7.addView(b2, h3f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        i7.addView(linearLayout2, h3f.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        o61 i102 = j4c.i(24, yxbVar, context, true);
        if (bf2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = kbf.b(context, 12.0f, cyb.s6, false, null);
            ps9.p(b32, 1, null, 2131752538);
            i7.addView(b32, h3f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        i7.addView(i102, h3f.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        vy0Var2.O0 = true;
        vy0Var2.p0(cyb.X5);
        vy0Var2.n(new wn1(zArr2, (byte) 8));
        if (lj7.e1().getInt("showchattagsinfo", 3) <= 0) {
        }
        vy0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, yxb yxbVar) {
        lj7 s1 = lj7.s1(i);
        s1.M0(Long.valueOf(-j));
        vy0 g = ps9.g(1, yxbVar, context, true);
        LinearLayout i2 = ps9.i(context, 1);
        g.N = i2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = cyb.A6;
        TextView b = kbf.b(context, 20.0f, i3, true, null);
        b.setText(hi6.M0(2131748345, null));
        linearLayout.addView(b, h3f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        ezb.s(imageView, i3, yxbVar, PorterDuff.Mode.SRC_IN);
        int i4 = cyb.c6;
        wv9 c0 = cyb.c0(cyb.u0(i4, yxbVar), 1, bm.M(18.0f));
        azb M = ezb.M(i4);
        imageView.setBackground(c0);
        ezb.j(imageView, c0, null, M, yxbVar);
        linearLayout.addView(imageView, h3f.t(32, 32, 21, 0, 0, 10, 0));
        i2.addView(linearLayout, h3f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final o61 i5 = j4c.i(24, yxbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i5.setText(hi6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748350 : z3 ? 2131748351 : 2131748352, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        ttb ttbVar = new ttb(i, j, yxbVar, context);
        ttbVar.setClipToOutline(true);
        ttbVar.setOutlineProvider(new otb());
        ezb.h(cyb.X5, yxbVar, ttbVar);
        ttbVar.a(user, str, z, z2, new xmc() { // from class: ktb
            @Override // xmc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i5.i(hi6.M0((isEmpty && !z && z5) ? 2131748350 : z5 ? 2131748351 : 2131748352, null), true, true);
            }
        });
        i2.addView(ttbVar, h3f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        mvb mvbVar = new mvb(22, yxbVar, context);
        mvbVar.setText(rlc.D(user) ? hi6.M0(2131748347, null) : hi6.a0(null, null, 2131748346, rlc.r(user)));
        i2.addView(mvbVar, h3f.t(-1, -2, 7, 0, 0, 0, 0));
        i2.addView(i5, h3f.t(-1, 48, 7, 14, 19, 14, 12));
        g.O0 = true;
        g.p0(cyb.U6);
        i5.setOnClickListener(new lh1(i5, ttbVar, s1, j, user, strArr, i, g, (!TextUtils.isEmpty(str) || z || z2) ? false : true, yxbVar));
        imageView.setOnClickListener(new lh(g, (byte) 6));
        g.show();
        EditTextBoldCursor textView = ttbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, xmc xmcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = lj7.s1(i).y1(user.id);
        lj7 s1 = lj7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        ab7 ab7Var = new ab7(i, tL_message, true, false);
        this.n = ab7Var;
        ab7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = bm.q;
        spannableStringBuilder.setSpan(new uc8((int) Math.min(point.x * 0.5f, bm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new uc8((int) Math.min(point.x * 0.44f, bm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        yra yraVar = this.c;
        yraVar.i6 = z3;
        yraVar.n6 = bf2.T(M0) && M0.megagroup;
        this.n.n0(null);
        yraVar.B3(this.n, null, false, false, false, false);
        ad0 ad0Var = this.d;
        ad0Var.q(user);
        this.e.g(user, ad0Var);
        this.w = xmcVar;
        this.x = true;
        this.f.o(str, hi6.M0((!TextUtils.isEmpty(str) || z) ? 2131748348 : 2131748349, null), false);
        this.x = false;
    }
}
