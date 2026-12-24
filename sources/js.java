// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.time.YearMonth;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class js extends gi9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ js(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(yd2 yd2Var, int i, boolean z) {
        int w;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        dc7 dc7Var;
        if (yd2Var != null) {
            fe2 fe2Var = yd2Var.Ab;
            fc7 messageObject = yd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    yd2Var.f3(true);
                    aw9 aw9Var = messageObject.z2;
                    ArrayList arrayList2 = aw9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) aw9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((azb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((azb) arrayList2.get(size)).getY() + yd2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.g1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (dc7Var = yd2Var.p3) == null) {
                        yd2Var.f3(true);
                        int i2 = yd2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        w = yd2Var.v1 ? nu9.w(10.0f, yd2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        w = (int) yd2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = dc7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            cc7 cc7Var = (cc7) arrayList.get(i3);
                            StaticLayout staticLayout = cc7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = cc7Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = w + ((int) (cc7Var.r(arrayList, fe2Var) + cc7Var.f + cc7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - cc7Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + cc7Var.r(arrayList, fe2Var) + w + cc7Var.f;
                                }
                                return (int) lineBottom;
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // gi9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((os) obj).f3.size();
            case 1:
                return ((tc0) obj).f3.size() + 1;
            case 2:
                return ((v91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                hc7 hc7Var = ((bd7) obj).r;
                if (hc7Var == null) {
                    return 0;
                }
                return hc7Var.f.size();
            default:
                return ((ne8) obj).f.size();
        }
    }

    @Override // gi9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((tc0) obj).f3.size()) {
                    return 1L;
                }
                return ((sc0) r3.get(i)).a;
            case 2:
                v91 v91Var = (v91) obj;
                return ((v91Var.J - (i / 12)) * 100) + (v91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // gi9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((tc0) this.d).f3.size() ? 1 : 0;
            case 5:
                return 0;
            default:
                return super.d(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0376  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], k0c, n1c] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        ?? r12;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        SparseArray sparseArray;
        BitmapDrawable bitmapDrawable;
        int i4;
        byte b = this.c;
        ?? r4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                ns nsVar = (ns) cj9Var.a;
                k96 k96Var = (k96) ((os) obj).f3.get(i);
                int i5 = ns.h;
                ms msVar = nsVar.c;
                int i6 = k96Var.b;
                int i7 = k96Var.d;
                msVar.setImageResource(i6);
                TextView textView = nsVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!k96Var.e || znc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(wi6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(wi6.M0(i7, null)));
                    gp2 gp2Var = new gp2(R.drawable.msg_mini_premiumlock, 0);
                    gp2Var.n = 1;
                    gp2Var.c(bm.M(13.0f));
                    spannableString.setSpan(gp2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = bm.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                nsVar.b(n6f.a(k96Var), false);
                int M = bm.M(18.0f);
                int i8 = p0c.c6;
                r1c.R(msVar, p0c.h0(M, M, M, M, 0, p0c.v0(r12, i8, false), -16777216), r12, r1c.M(i8), r12);
                msVar.setForeground(k96Var.c);
                break;
            case 1:
                tc0 tc0Var = (tc0) obj;
                xc0 xc0Var = tc0Var.k3;
                ArrayList arrayList = tc0Var.f3;
                uc0 uc0Var = (uc0) cj9Var.a;
                if (cj9Var.f != 0) {
                    uc0Var.d = true;
                    i2 = ((e) xc0Var).currentAccount;
                    boolean z3 = !znc.h(i2).p();
                    if (uc0Var.w != z3) {
                        uc0Var.w = z3;
                        uc0Var.invalidate();
                    }
                    uc0Var.a = tc0Var.j3;
                    z = tc0Var.h3 == 1;
                    if (uc0Var.c != z) {
                        uc0Var.c = z;
                        uc0Var.invalidate();
                        break;
                    }
                } else {
                    uc0Var.d = false;
                    sc0 sc0Var = (sc0) arrayList.get(i);
                    if (sc0Var.b) {
                        i3 = ((e) xc0Var).currentAccount;
                        if (!znc.h(i3).p()) {
                            z2 = true;
                            if (uc0Var.w != z2) {
                                uc0Var.w = z2;
                                uc0Var.invalidate();
                            }
                            uc0Var.a = sc0Var;
                            z = tc0Var.h3 == ((sc0) arrayList.get(i)).a;
                            if (uc0Var.c == z) {
                                uc0Var.c = z;
                                uc0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (uc0Var.w != z2) {
                    }
                    uc0Var.a = sc0Var;
                    if (tc0Var.h3 == ((sc0) arrayList.get(i)).a) {
                    }
                    if (uc0Var.c == z) {
                    }
                }
                break;
            case 2:
                s91 s91Var = (s91) cj9Var.a;
                v91 v91Var = (v91) obj;
                int i9 = v91Var.J - (i / 12);
                int i10 = v91Var.K - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = s91Var.b;
                SparseArray sparseArray2 = (SparseArray) v91Var.T.get((i9 * 100) + i10);
                v91 v91Var2 = s91Var.y;
                boolean z4 = (i9 == s91Var.b && i10 == s91Var.c) ? false : true;
                s91Var.b = i9;
                s91Var.c = i10;
                s91Var.n = sparseArray2;
                if (z4 && s91Var.r != null) {
                    for (int i12 = 0; i12 < s91Var.r.size(); i12++) {
                        ((ImageReceiver) s91Var.r.valueAt(i12)).J();
                        ((ImageReceiver) s91Var.r.valueAt(i12)).n0(null);
                    }
                    s91Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (s91Var.r == null) {
                        s91Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (s91Var.r.get(keyAt, r4) == null && ((t91) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.n0(s91Var);
                            fc7 fc7Var = ((t91) sparseArray2.get(keyAt)).a;
                            if (fc7Var != null) {
                                boolean y2 = fc7Var.y2();
                                if (fc7.V4(fc7Var.k)) {
                                    TLRPC.Document I0 = fc7Var.I0();
                                    TLRPC.PhotoSize y = uf4.y(I0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize y3 = uf4.y(I0.thumbs, xw7.q5, false, r4, false);
                                    if (y == y3) {
                                        y3 = r4;
                                    }
                                    if (y != null) {
                                        if (fc7Var.I1 != null) {
                                            imageReceiver.b0(gu5.c(y3, I0), y2 ? "5_5_b" : "44_44", fc7Var.I1, null, fc7Var, 0);
                                        } else {
                                            imageReceiver.Z(gu5.c(y3, I0), y2 ? "5_5_b" : "44_44", gu5.c(y, I0), "b", null, fc7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = fc7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !fc7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize y4 = uf4.y(fc7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize y5 = uf4.y(fc7Var.p0, xw7.q5, false, y4, false);
                                        if (!fc7Var.z0) {
                                            i4 = ((e) v91Var2).currentAccount;
                                            if (!ot3.q(i4).d(fc7Var)) {
                                                BitmapDrawable bitmapDrawable2 = fc7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.b0(null, null, bitmapDrawable2, null, fc7Var, 0);
                                                } else {
                                                    imageReceiver.Z(null, null, gu5.f(y4, fc7Var.n0), "b", null, fc7Var, 0);
                                                }
                                            }
                                        }
                                        if (y5 == y4) {
                                            y4 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = fc7Var.I1;
                                        TLObject tLObject = fc7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            gu5 f = gu5.f(y5, tLObject);
                                            String str = y2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = fc7Var.I1;
                                            if (y5 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = y5.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.X(f, str, null, null, bitmapDrawable, r19, null, fc7Var, fc7.d6(fc7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.X(gu5.f(y5, tLObject), y2 ? "5_5_b" : "44_44", gu5.f(y4, fc7Var.n0), "b", null, y5 != null ? y5.size : 0L, null, fc7Var, fc7.d6(fc7Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.o0(bm.M(22.0f));
                                s91Var.r.put(keyAt, imageReceiver);
                                i13++;
                                sparseArray2 = sparseArray;
                                r4 = 0;
                            }
                        }
                        sparseArray = sparseArray2;
                        i13++;
                        sparseArray2 = sparseArray;
                        r4 = 0;
                    }
                }
                int i14 = i10 + 1;
                s91Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                s91Var.e = (calendar.get(7) + 6) % 7;
                s91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = s91Var.d + s91Var.e;
                s91Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                s91Var.a.l(wi6.e0(calendar.getTimeInMillis() / 1000, true), false);
                v91Var2.C0(s91Var, false);
                s91Var.c(v91Var.Q, v91Var.R);
                s91Var.b(1.0f);
                v91Var.C0(s91Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                bd7 bd7Var = (bd7) obj;
                cv cvVar = bd7Var.f;
                int i16 = bd7Var.a;
                hc7 hc7Var = bd7Var.r;
                if (hc7Var != null && cj9Var.f == 0) {
                    yd2 yd2Var = (yd2) cj9Var.a;
                    yd2Var.setInvalidateSpoilersParent(hc7Var.i);
                    yd2Var.N3(cvVar.getMeasuredWidth(), cvVar.getMeasuredHeight());
                    int i1 = yd2Var.getMessageObject() != null ? yd2Var.getMessageObject().i1() : 0;
                    if (i16 == 2) {
                        bd7Var.d0.d.b((fc7) bd7Var.r.f.get(i));
                    }
                    fc7 fc7Var2 = (fc7) bd7Var.r.f.get(i);
                    hc7 hc7Var2 = bd7Var.r;
                    yd2Var.K3(fc7Var2, (ac7) hc7Var2.d.get(((fc7) hc7Var2.f.get(i)).g1()), true, true, false);
                    if (i16 == 1) {
                        yd2Var.setDelegate(new bm2((byte) 22));
                    }
                    if (bd7Var.r.f.size() > 1) {
                        yd2Var.x3(i16 == 1, false);
                        boolean z5 = i1 == ((fc7) bd7Var.r.f.get(i)).i1();
                        hc7 hc7Var3 = bd7Var.r;
                        boolean z6 = hc7Var3.g.get(((fc7) hc7Var3.f.get(i)).i1(), false);
                        yd2Var.z3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) cj9Var.a;
                ne8 ne8Var = (ne8) obj;
                textView2.setText((CharSequence) ne8Var.f.get(i));
                textView2.setTextColor(i == ne8Var.d ? ne8Var.F : ne8Var.E);
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                ns nsVar = new ns(context);
                Paint paint = new Paint(1);
                nsVar.a = paint;
                Paint paint2 = new Paint(1);
                nsVar.b = paint2;
                nsVar.setOrientation(1);
                nsVar.setWillNotDraw(false);
                ms msVar = new ms(context);
                nsVar.c = msVar;
                msVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                nsVar.addView(msVar, o6f.r(58, 58, 1));
                TextView textView = new TextView(context);
                nsVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(p0c.v0(null, p0c.A6, false));
                nsVar.addView(textView, o6f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, bm.M(0.5f)));
                paint2.setColor(-1);
                return new lh9(nsVar);
            case 1:
                tc0 tc0Var = (tc0) obj;
                return new lh9(new uc0(tc0Var.k3, tc0Var.getContext()));
            case 2:
                return new lh9(new s91((v91) obj, viewGroup.getContext()));
            case 3:
                return new lh9(((q72) obj).M);
            case 4:
                return new lh9(new wb((byte) 7, ((m92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                bd7 bd7Var = (bd7) obj;
                hd7 hd7Var = bd7Var.d0;
                zc7 zc7Var = new zc7(this, context2, hd7Var.x, bd7Var.K, hd7Var.G);
                zc7Var.setClipChildren(false);
                zc7Var.setClipToPadding(false);
                zc7Var.setDelegate(new ad7(this));
                return new lh9(zc7Var);
            default:
                ud6 ud6Var = new ud6(viewGroup.getContext(), null);
                ud6Var.setGravity(17);
                ud6Var.setTypeface(bm.o());
                ud6Var.setTextSize(1, 14.0f);
                ud6Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                ud6Var.setEllipsize(TextUtils.TruncateAt.END);
                ud6Var.setSingleLine();
                ud6Var.setMaxLines(1);
                ud6Var.setLayoutParams(new oi9(-2, bm.M(28.0f)));
                cdf.b(ud6Var, 0.075f, 1.4f);
                return new lh9(ud6Var);
        }
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                bd7 bd7Var = (bd7) this.d;
                vc7 vc7Var = bd7Var.e;
                hd7 hd7Var = bd7Var.d0;
                if (bd7Var.r != null && (i = bd7Var.a) != 1) {
                    View view = cj9Var.a;
                    if (view instanceof yd2) {
                        yd2 yd2Var = (yd2) view;
                        if (i != 0) {
                            yd2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            ac7 c = bd7Var.c(yd2Var.getMessageObject());
                            yd2Var.setDrawSelectionBackground(c == null);
                            yd2Var.z3(true, c == null, false);
                            jc7 jc7Var = hd7Var.d;
                            if (!jc7Var.i && jc7Var.d != null && bd7Var.d(yd2Var)) {
                                fc7 messageObject = yd2Var.getMessageObject();
                                jc7 jc7Var2 = hd7Var.d;
                                ov1 ov1Var = jc7Var2.d;
                                if (ov1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = jc7Var2.e) < 0 || jc7Var2.f <= i2)) {
                                    String str = ov1Var.i;
                                    int[] f = str == null ? null : ew9.f(messageObject, str, ov1Var.o);
                                    jc7 jc7Var3 = hd7Var.d;
                                    if (f != null) {
                                        jc7Var3.e = f[0];
                                        jc7Var3.f = f[1];
                                    } else {
                                        jc7Var3.e = 0;
                                        jc7Var3.f = Math.min(pk7.u1(hd7Var.x).n4.c2.f(), ov1.d(messageObject));
                                    }
                                }
                            }
                            jc7 jc7Var4 = hd7Var.d;
                            if (!jc7Var4.i && jc7Var4.d != null && jc7Var4.e >= 0 && bd7Var.d(yd2Var) && !vc7Var.w()) {
                                jc7 jc7Var5 = hd7Var.d;
                                vc7Var.Z(yd2Var, jc7Var5.e, jc7Var5.f);
                                if (bd7Var.c0) {
                                    bd7Var.M = D(yd2Var, hd7Var.d.e, false);
                                    bd7Var.N = D(yd2Var, hd7Var.d.f, true);
                                    bd7Var.O = true;
                                    bd7Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(cj9 cj9Var, int i) {
    }

    private final void F(cj9 cj9Var, int i) {
    }
}
