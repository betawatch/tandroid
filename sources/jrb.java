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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jrb extends LinearLayout {
    public final int a;
    public final long b;
    public final wpa c;
    public final uc0 d;
    public final gf0 e;
    public final to8 f;
    public final ao h;
    public k97 n;
    public boolean r;
    public boolean s;
    public mkc w;
    public boolean x;
    public float y;

    public jrb(int i, long j, nvb nvbVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ca1 ca1Var = new ca1((byte) 9, context, this);
        ca1Var.P(jt8.d(null, i, j, svb.I.o()));
        wpa wpaVar = new wpa(context, i);
        this.c = wpaVar;
        ca1Var.addView(wpaVar, n0f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.e = gf0Var;
        gf0Var.setRoundRadius(ul.M(21.0f));
        ca1Var.addView(gf0Var, n0f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ca1Var, n0f.r(-1, -2, 7));
        to8 to8Var = new to8(context, 0, null, nvbVar);
        this.f = to8Var;
        EditTextBoldCursor textView = to8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        to8Var.setTextRight(yt7.y1);
        ImageView k = xg4.k(context, R.drawable.menu_delete_old);
        qwb.s(k, svb.y6, nvbVar, PorterDuff.Mode.SRC_IN);
        to8Var.addView(k, n0f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        b7f.a(k);
        k.setOnClickListener(new k(textView, (byte) 2));
        ao aoVar = new ao(context, false, true, false);
        this.h = aoVar;
        aoVar.n = false;
        aoVar.setTypeface(ul.o());
        qwb.U(aoVar, svb.q7, nvbVar);
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setGravity(17);
        aoVar.setAllowCancel(true);
        aoVar.setScaleProperty(0.6f);
        to8Var.addView(aoVar, n0f.d(56, 50.0f, yt7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new fm6(this, (byte) 17));
        addView(to8Var, n0f.r(-1, -2, 7));
        wpaVar.setDelegate(new cxa(this, textView, false, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final nvb nvbVar) {
        String str2;
        int i2;
        qy0 qy0Var;
        int i3;
        int i4;
        boolean z4;
        qy0 qy0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        TLRPC.Chat M0 = qh7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        qy0 h = to9.h(1, nvbVar, context, true);
        LinearLayout j2 = to9.j(context, 1);
        h.N = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        gf0 gf0Var = new gf0(context);
        gf0Var.setImageResource(R.drawable.large_user_tag);
        gf0Var.setBackground(svb.K(ul.M(80.0f), i7));
        j2.addView(gf0Var, n0f.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = svb.G6;
        TextView b = s8f.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(fg6.M0(z5 ? 2131743872 : z ? 2131743880 : 2131743874, null));
        j2.addView(b, n0f.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = s8f.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(ul.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752165;
            } else if (z) {
                i5 = 2131752166;
            } else {
                str2 = "";
            }
            str2 = fg6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                qy0Var = h;
                spannableStringBuilder.setSpan(new lr4(svb.ee, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(ul.I2(ul.U2(fg6.a0(null, null, !z5 ? 2131743873 : z ? 2131743881 : 2131743875, ijc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, n0f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, n0f.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    grb grbVar = new grb(context, i6);
                    grbVar.setDelegate(new hrb(i4 == 1, z5));
                    irb irbVar = new irb(context, grbVar);
                    irbVar.P(jt8.d(null, i6, j, svb.I.o()));
                    irbVar.addView(grbVar, n0f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(irbVar, n0f.q(0, -1, 1.0f, yt7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    irbVar.setClipToOutline(true);
                    irbVar.setOutlineProvider(new drb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = qh7.s1(i6).y1(user.id);
                    tL_message.peer_id = qh7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    k97 k97Var = new k97(i6, tL_message, true, false);
                    k97Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new ta8(ul.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new ta8(ul.M(160.0f)), 2, 3, 33);
                    k97Var.v = spannableStringBuilder2;
                    grbVar.h6 = true;
                    grbVar.m6 = se2.T(M0) && M0.megagroup;
                    k97Var.n0(null);
                    grbVar.w3(k97Var, null, false, false, false, false);
                    grbVar.setTranslationX(-ul.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                g61 i9 = pvb.i(24, nvbVar, context, true);
                z4 = (!se2.w(25, M0) && (!z || ((!z2 && z3) || ijc.D(user)))) || (se2.h(M0) && ijc.D(user));
                if (!z4 && !se2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = s8f.b(context, 12.0f, svb.y6, false, null);
                    to9.q(b3, 1, null, 2131752537);
                    j2.addView(b3, n0f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(i9, n0f.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i9.setText(m2b.f2(fg6.M0(2131743485, null)));
                    qy0 qy0Var3 = qy0Var;
                    i9.setOnClickListener(new vpb(qy0Var3, zArr, (byte) 3));
                    qy0Var2 = qy0Var3;
                } else {
                    final qy0 qy0Var4 = qy0Var;
                    i9.setText(fg6.M0(ijc.D(user) ? TextUtils.isEmpty(str) ? 2131743879 : 2131743877 : TextUtils.isEmpty(str) ? 2131743878 : 2131743876, null));
                    qy0Var2 = qy0Var4;
                    i9.setOnClickListener(new View.OnClickListener() { // from class: brb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            qy0.this.dismiss();
                            jrb.c(context, i, j, user, str, z, z2, nvbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            qh7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                qy0Var2.O0 = true;
                qy0Var2.p0(svb.d6);
                qy0Var2.n(new vn1(zArr, (byte) 8));
                if (qh7.e1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    qy0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, nvbVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        qy0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(svb.r1(0.1f, i2));
        spannableStringBuilder.setSpan(new frb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(ul.I2(ul.U2(fg6.a0(null, null, !z5 ? 2131743873 : z ? 2131743881 : 2131743875, ijc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, n0f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, n0f.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        g61 i92 = pvb.i(24, nvbVar, context, true);
        if (se2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = s8f.b(context, 12.0f, svb.y6, false, null);
            to9.q(b32, 1, null, 2131752537);
            j2.addView(b32, n0f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(i92, n0f.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        qy0Var2.O0 = true;
        qy0Var2.p0(svb.d6);
        qy0Var2.n(new vn1(zArr2, (byte) 8));
        if (qh7.e1().getInt("showchattagsinfo", 3) <= 0) {
        }
        qy0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, nvb nvbVar) {
        qh7 s1 = qh7.s1(i);
        s1.M0(Long.valueOf(-j));
        qy0 h = to9.h(1, nvbVar, context, true);
        LinearLayout j2 = to9.j(context, 1);
        h.N = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = svb.G6;
        TextView b = s8f.b(context, 20.0f, i2, true, null);
        b.setText(fg6.M0(2131748371, null));
        linearLayout.addView(b, n0f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        qwb.s(imageView, i2, nvbVar, PorterDuff.Mode.SRC_IN);
        int i3 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i3, nvbVar), 1, ul.M(18.0f));
        mwb M = qwb.M(i3);
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, M, nvbVar);
        linearLayout.addView(imageView, n0f.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, n0f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final g61 i4 = pvb.i(24, nvbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i4.setText(fg6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748376 : z3 ? 2131748377 : 2131748378, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        jrb jrbVar = new jrb(i, j, nvbVar, context);
        jrbVar.setClipToOutline(true);
        jrbVar.setOutlineProvider(new erb());
        qwb.h(svb.d6, nvbVar, jrbVar);
        jrbVar.a(user, str, z, z2, new mkc() { // from class: arb
            @Override // mkc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i4.i(fg6.M0((isEmpty && !z && z5) ? 2131748376 : z5 ? 2131748377 : 2131748378, null), true, true);
            }
        });
        j2.addView(jrbVar, n0f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        atb atbVar = new atb(22, nvbVar, context);
        atbVar.setText(ijc.D(user) ? fg6.M0(2131748373, null) : fg6.a0(null, null, 2131748372, ijc.r(user)));
        j2.addView(atbVar, n0f.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i4, n0f.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(svb.a7);
        i4.setOnClickListener(new gh1(i4, jrbVar, s1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, nvbVar));
        imageView.setOnClickListener(new fh(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = jrbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, mkc mkcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = qh7.s1(i).y1(user.id);
        qh7 s1 = qh7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        k97 k97Var = new k97(i, tL_message, true, false);
        this.n = k97Var;
        k97Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = ul.q;
        spannableStringBuilder.setSpan(new ta8((int) Math.min(point.x * 0.5f, ul.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new ta8((int) Math.min(point.x * 0.44f, ul.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        wpa wpaVar = this.c;
        wpaVar.h6 = z3;
        wpaVar.m6 = se2.T(M0) && M0.megagroup;
        this.n.n0(null);
        wpaVar.w3(this.n, null, false, false, false, false);
        uc0 uc0Var = this.d;
        uc0Var.q(user);
        this.e.g(user, uc0Var);
        this.w = mkcVar;
        this.x = true;
        this.f.o(str, fg6.M0((!TextUtils.isEmpty(str) || z) ? 2131748374 : 2131748375, null), false);
        this.x = false;
    }
}
