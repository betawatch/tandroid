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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class esb extends LinearLayout {
    public final int a;
    public final long b;
    public final sqa c;
    public final zc0 d;
    public final lf0 e;
    public final aq8 f;
    public final io h;
    public pa7 n;
    public boolean r;
    public boolean s;
    public glc w;
    public boolean x;
    public float y;

    public esb(int i, long j, iwb iwbVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ha1 ha1Var = new ha1((byte) 9, context, this);
        ha1Var.P(pu8.d(null, i, j, nwb.I.o()));
        sqa sqaVar = new sqa(context, i);
        this.c = sqaVar;
        ha1Var.addView(sqaVar, k1f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new zc0((iwb) null);
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        lf0Var.setRoundRadius(bm.M(21.0f));
        ha1Var.addView(lf0Var, k1f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ha1Var, k1f.r(-1, -2, 7));
        aq8 aq8Var = new aq8(context, 0, null, iwbVar);
        this.f = aq8Var;
        EditTextBoldCursor textView = aq8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        aq8Var.setTextRight(dv7.y1);
        ImageView k = bh4.k(context, R.drawable.menu_delete_old);
        lxb.s(k, nwb.y6, iwbVar, PorterDuff.Mode.SRC_IN);
        aq8Var.addView(k, k1f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        w7f.a(k);
        byte b = 3;
        k.setOnClickListener(new k(textView, b));
        io ioVar = new io(context, false, true, false);
        this.h = ioVar;
        ioVar.n = false;
        ioVar.setTypeface(bm.o());
        lxb.U(ioVar, nwb.q7, iwbVar);
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setGravity(17);
        ioVar.setAllowCancel(true);
        ioVar.setScaleProperty(0.6f);
        aq8Var.addView(ioVar, k1f.d(56, 50.0f, dv7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new sl6(this, (byte) 19));
        addView(aq8Var, k1f.r(-1, -2, 7));
        sqaVar.setDelegate(new yxa(this, textView, false, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final iwb iwbVar) {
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
        TLRPC.Chat M0 = xi7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        vy0 h = op9.h(1, iwbVar, context, true);
        LinearLayout j2 = op9.j(context, 1);
        h.N = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        lf0 lf0Var = new lf0(context);
        lf0Var.setImageResource(R.drawable.large_user_tag);
        lf0Var.setBackground(nwb.K(bm.M(80.0f), i7));
        j2.addView(lf0Var, k1f.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = nwb.G6;
        TextView b = n9f.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(kh6.M0(z5 ? 2131743863 : z ? 2131743871 : 2131743865, null));
        j2.addView(b, k1f.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = n9f.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(bm.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752165;
            } else if (z) {
                i5 = 2131752166;
            } else {
                str2 = "";
            }
            str2 = kh6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                vy0Var = h;
                spannableStringBuilder.setSpan(new rr4(nwb.ee, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(bm.J2(bm.V2(kh6.a0(null, null, !z5 ? 2131743864 : z ? 2131743872 : 2131743866, bkc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, k1f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, k1f.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    bsb bsbVar = new bsb(context, i6);
                    bsbVar.setDelegate(new csb(i4 == 1, z5));
                    dsb dsbVar = new dsb(context, bsbVar);
                    dsbVar.P(pu8.d(null, i6, j, nwb.I.o()));
                    dsbVar.addView(bsbVar, k1f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(dsbVar, k1f.q(0, -1, 1.0f, dv7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    dsbVar.setClipToOutline(true);
                    dsbVar.setOutlineProvider(new yrb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = xi7.s1(i6).y1(user.id);
                    tL_message.peer_id = xi7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    pa7 pa7Var = new pa7(i6, tL_message, true, false);
                    pa7Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new yb8(bm.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new yb8(bm.M(160.0f)), 2, 3, 33);
                    pa7Var.v = spannableStringBuilder2;
                    bsbVar.h6 = true;
                    bsbVar.m6 = we2.T(M0) && M0.megagroup;
                    pa7Var.n0(null);
                    bsbVar.w3(pa7Var, null, false, false, false, false);
                    bsbVar.setTranslationX(-bm.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                l61 i9 = kwb.i(24, iwbVar, context, true);
                z4 = (!we2.w(25, M0) && (!z || ((!z2 && z3) || bkc.D(user)))) || (we2.h(M0) && bkc.D(user));
                if (!z4 && !we2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = n9f.b(context, 12.0f, nwb.y6, false, null);
                    op9.q(b3, 1, null, 2131752537);
                    j2.addView(b3, k1f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(i9, k1f.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i9.setText(h3b.f2(kh6.M0(2131743476, null)));
                    vy0 vy0Var3 = vy0Var;
                    i9.setOnClickListener(new ahb(vy0Var3, zArr, (byte) 5));
                    vy0Var2 = vy0Var3;
                } else {
                    final vy0 vy0Var4 = vy0Var;
                    i9.setText(kh6.M0(bkc.D(user) ? TextUtils.isEmpty(str) ? 2131743870 : 2131743868 : TextUtils.isEmpty(str) ? 2131743869 : 2131743867, null));
                    vy0Var2 = vy0Var4;
                    i9.setOnClickListener(new View.OnClickListener() { // from class: wrb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            vy0.this.dismiss();
                            esb.c(context, i, j, user, str, z, z2, iwbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            xi7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                vy0Var2.O0 = true;
                vy0Var2.p0(nwb.d6);
                vy0Var2.n(new ao1(zArr, (byte) 8));
                if (xi7.e1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    vy0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, iwbVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        vy0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(nwb.r1(0.1f, i2));
        spannableStringBuilder.setSpan(new asb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(bm.J2(bm.V2(kh6.a0(null, null, !z5 ? 2131743864 : z ? 2131743872 : 2131743866, bkc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, k1f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, k1f.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        l61 i92 = kwb.i(24, iwbVar, context, true);
        if (we2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = n9f.b(context, 12.0f, nwb.y6, false, null);
            op9.q(b32, 1, null, 2131752537);
            j2.addView(b32, k1f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(i92, k1f.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        vy0Var2.O0 = true;
        vy0Var2.p0(nwb.d6);
        vy0Var2.n(new ao1(zArr2, (byte) 8));
        if (xi7.e1().getInt("showchattagsinfo", 3) <= 0) {
        }
        vy0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, iwb iwbVar) {
        xi7 s1 = xi7.s1(i);
        s1.M0(Long.valueOf(-j));
        vy0 h = op9.h(1, iwbVar, context, true);
        LinearLayout j2 = op9.j(context, 1);
        h.N = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = nwb.G6;
        TextView b = n9f.b(context, 20.0f, i2, true, null);
        b.setText(kh6.M0(2131748362, null));
        linearLayout.addView(b, k1f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.SRC_IN);
        int i3 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.w0(i3, iwbVar), 1, bm.M(18.0f));
        hxb M = lxb.M(i3);
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, M, iwbVar);
        linearLayout.addView(imageView, k1f.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, k1f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final l61 i4 = kwb.i(24, iwbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i4.setText(kh6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748367 : z3 ? 2131748368 : 2131748369, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        esb esbVar = new esb(i, j, iwbVar, context);
        esbVar.setClipToOutline(true);
        esbVar.setOutlineProvider(new zrb());
        lxb.h(nwb.d6, iwbVar, esbVar);
        esbVar.a(user, str, z, z2, new glc() { // from class: vrb
            @Override // glc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i4.i(kh6.M0((isEmpty && !z && z5) ? 2131748367 : z5 ? 2131748368 : 2131748369, null), true, true);
            }
        });
        j2.addView(esbVar, k1f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        wtb wtbVar = new wtb(22, iwbVar, context);
        wtbVar.setText(bkc.D(user) ? kh6.M0(2131748364, null) : kh6.a0(null, null, 2131748363, bkc.r(user)));
        j2.addView(wtbVar, k1f.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i4, k1f.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(nwb.a7);
        i4.setOnClickListener(new kh1(i4, esbVar, s1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, iwbVar));
        imageView.setOnClickListener(new lh(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = esbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, glc glcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = xi7.s1(i).y1(user.id);
        xi7 s1 = xi7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        pa7 pa7Var = new pa7(i, tL_message, true, false);
        this.n = pa7Var;
        pa7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = bm.q;
        spannableStringBuilder.setSpan(new yb8((int) Math.min(point.x * 0.5f, bm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new yb8((int) Math.min(point.x * 0.44f, bm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        sqa sqaVar = this.c;
        sqaVar.h6 = z3;
        sqaVar.m6 = we2.T(M0) && M0.megagroup;
        this.n.n0(null);
        sqaVar.w3(this.n, null, false, false, false, false);
        zc0 zc0Var = this.d;
        zc0Var.q(user);
        this.e.g(user, zc0Var);
        this.w = glcVar;
        this.x = true;
        this.f.o(str, kh6.M0((!TextUtils.isEmpty(str) || z) ? 2131748365 : 2131748366, null), false);
        this.x = false;
    }
}
