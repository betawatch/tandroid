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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jt extends to9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jt(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(wf2 wf2Var, int i, boolean z) {
        int v;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        th7 th7Var;
        if (wf2Var != null) {
            dg2 dg2Var = wf2Var.Hb;
            vh7 messageObject = wf2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    wf2Var.h3(true);
                    m2a m2aVar = messageObject.z2;
                    ArrayList arrayList2 = m2aVar.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) m2aVar.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((aqd) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((aqd) arrayList2.get(size)).getY() + wf2Var.x0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.g1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (th7Var = wf2Var.s3) == null) {
                        wf2Var.h3(true);
                        int i2 = wf2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        v = wf2Var.y1 ? de9.v(10.0f, wf2Var.Z1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) wf2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = th7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            sh7 sh7Var = (sh7) arrayList.get(i3);
                            StaticLayout staticLayout = sh7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = sh7Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (sh7Var.r(arrayList, dg2Var) + sh7Var.f + sh7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - sh7Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + sh7Var.r(arrayList, dg2Var) + v + sh7Var.f;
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

    @Override // to9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ot) obj).i3.size();
            case 1:
                return ((ce0) obj).i3.size() + 1;
            case 2:
                return ((ib1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                xh7 xh7Var = ((ri7) obj).r;
                if (xh7Var == null) {
                    return 0;
                }
                return xh7Var.f.size();
            default:
                return ((xk8) obj).f.size();
        }
    }

    @Override // to9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((ce0) obj).i3.size()) {
                    return 1L;
                }
                return ((be0) r3.get(i)).a;
            case 2:
                ib1 ib1Var = (ib1) obj;
                return ((ib1Var.M - (i / 12)) * 100) + (ib1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // to9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((ce0) this.d).i3.size() ? 1 : 0;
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
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], krd, msd] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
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
                nt ntVar = (nt) pp9Var.a;
                df6 df6Var = (df6) ((ot) obj).i3.get(i);
                int i5 = nt.h;
                mt mtVar = ntVar.c;
                int i6 = df6Var.b;
                int i7 = df6Var.d;
                mtVar.setImageResource(i6);
                TextView textView = ntVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!df6Var.e || mfe.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(qo6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(qo6.M0(i7, null)));
                    hr2 hr2Var = new hr2(R.drawable.msg_mini_premiumlock, 0);
                    hr2Var.n = 1;
                    hr2Var.c(an.M(13.0f));
                    spannableString.setSpan(hr2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = an.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                ntVar.b(szg.a(df6Var), false);
                int M = an.M(18.0f);
                int i8 = ord.c6;
                qsd.R(mtVar, ord.h0(M, M, M, M, 0, ord.v0(r12, i8, false), -16777216), r12, qsd.M(i8), r12);
                mtVar.setForeground(df6Var.c);
                break;
            case 1:
                ce0 ce0Var = (ce0) obj;
                ge0 ge0Var = ce0Var.n3;
                ArrayList arrayList = ce0Var.i3;
                de0 de0Var = (de0) pp9Var.a;
                if (pp9Var.f != 0) {
                    de0Var.d = true;
                    i2 = ((e) ge0Var).currentAccount;
                    boolean z3 = !mfe.h(i2).p();
                    if (de0Var.w != z3) {
                        de0Var.w = z3;
                        de0Var.invalidate();
                    }
                    de0Var.a = ce0Var.m3;
                    z = ce0Var.k3 == 1;
                    if (de0Var.c != z) {
                        de0Var.c = z;
                        de0Var.invalidate();
                        break;
                    }
                } else {
                    de0Var.d = false;
                    be0 be0Var = (be0) arrayList.get(i);
                    if (be0Var.b) {
                        i3 = ((e) ge0Var).currentAccount;
                        if (!mfe.h(i3).p()) {
                            z2 = true;
                            if (de0Var.w != z2) {
                                de0Var.w = z2;
                                de0Var.invalidate();
                            }
                            de0Var.a = be0Var;
                            z = ce0Var.k3 == ((be0) arrayList.get(i)).a;
                            if (de0Var.c == z) {
                                de0Var.c = z;
                                de0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (de0Var.w != z2) {
                    }
                    de0Var.a = be0Var;
                    if (ce0Var.k3 == ((be0) arrayList.get(i)).a) {
                    }
                    if (de0Var.c == z) {
                    }
                }
                break;
            case 2:
                fb1 fb1Var = (fb1) pp9Var.a;
                ib1 ib1Var = (ib1) obj;
                int i9 = ib1Var.M - (i / 12);
                int i10 = ib1Var.N - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = fb1Var.b;
                SparseArray sparseArray2 = (SparseArray) ib1Var.W.get((i9 * 100) + i10);
                ib1 ib1Var2 = fb1Var.y;
                boolean z4 = (i9 == fb1Var.b && i10 == fb1Var.c) ? false : true;
                fb1Var.b = i9;
                fb1Var.c = i10;
                fb1Var.n = sparseArray2;
                if (z4 && fb1Var.r != null) {
                    for (int i12 = 0; i12 < fb1Var.r.size(); i12++) {
                        ((ImageReceiver) fb1Var.r.valueAt(i12)).J();
                        ((ImageReceiver) fb1Var.r.valueAt(i12)).o0(null);
                    }
                    fb1Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (fb1Var.r == null) {
                        fb1Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (fb1Var.r.get(keyAt, r4) == null && ((gb1) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.o0(fb1Var);
                            vh7 vh7Var = ((gb1) sparseArray2.get(keyAt)).a;
                            if (vh7Var != null) {
                                boolean C2 = vh7Var.C2();
                                if (vh7.X4(vh7Var.k)) {
                                    TLRPC.Document I0 = vh7Var.I0();
                                    TLRPC.PhotoSize y = hk4.y(I0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize y2 = hk4.y(I0.thumbs, e38.q5, false, r4, false);
                                    if (y == y2) {
                                        y2 = r4;
                                    }
                                    if (y != null) {
                                        if (vh7Var.I1 != null) {
                                            imageReceiver.c0(oz5.c(y2, I0), C2 ? "5_5_b" : "44_44", vh7Var.I1, null, vh7Var, 0);
                                        } else {
                                            imageReceiver.a0(oz5.c(y2, I0), C2 ? "5_5_b" : "44_44", oz5.c(y, I0), "b", null, vh7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = vh7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !vh7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize y3 = hk4.y(vh7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize y4 = hk4.y(vh7Var.p0, e38.q5, false, y3, false);
                                        if (!vh7Var.z0) {
                                            i4 = ((e) ib1Var2).currentAccount;
                                            if (!cx3.q(i4).d(vh7Var)) {
                                                BitmapDrawable bitmapDrawable2 = vh7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.c0(null, null, bitmapDrawable2, null, vh7Var, 0);
                                                } else {
                                                    imageReceiver.a0(null, null, oz5.f(y3, vh7Var.n0), "b", null, vh7Var, 0);
                                                }
                                            }
                                        }
                                        if (y4 == y3) {
                                            y3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = vh7Var.I1;
                                        TLObject tLObject = vh7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            oz5 f = oz5.f(y4, tLObject);
                                            String str = C2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = vh7Var.I1;
                                            if (y4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = y4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Y(f, str, null, null, bitmapDrawable, r19, null, vh7Var, vh7.f6(vh7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Y(oz5.f(y4, tLObject), C2 ? "5_5_b" : "44_44", oz5.f(y3, vh7Var.n0), "b", null, y4 != null ? y4.size : 0L, null, vh7Var, vh7.f6(vh7Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.p0(an.M(22.0f));
                                fb1Var.r.put(keyAt, imageReceiver);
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
                fb1Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                fb1Var.e = (calendar.get(7) + 6) % 7;
                fb1Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = fb1Var.d + fb1Var.e;
                fb1Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                fb1Var.a.l(qo6.e0(calendar.getTimeInMillis() / 1000, true), false);
                ib1Var2.J0(fb1Var, false);
                fb1Var.c(ib1Var.T, ib1Var.U);
                fb1Var.b(1.0f);
                ib1Var.J0(fb1Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                ri7 ri7Var = (ri7) obj;
                cw cwVar = ri7Var.f;
                int i16 = ri7Var.a;
                xh7 xh7Var = ri7Var.r;
                if (xh7Var != null && pp9Var.f == 0) {
                    wf2 wf2Var = (wf2) pp9Var.a;
                    wf2Var.setInvalidateSpoilersParent(xh7Var.i);
                    wf2Var.P3(cwVar.getMeasuredWidth(), cwVar.getMeasuredHeight());
                    int i1 = wf2Var.getMessageObject() != null ? wf2Var.getMessageObject().i1() : 0;
                    if (i16 == 2) {
                        ri7Var.g0.d.b((vh7) ri7Var.r.f.get(i));
                    }
                    vh7 vh7Var2 = (vh7) ri7Var.r.f.get(i);
                    xh7 xh7Var2 = ri7Var.r;
                    wf2Var.M3(vh7Var2, (qh7) xh7Var2.d.get(((vh7) xh7Var2.f.get(i)).g1()), true, true, false);
                    if (i16 == 1) {
                        wf2Var.setDelegate(new vqh((byte) 22));
                    }
                    if (ri7Var.r.f.size() > 1) {
                        wf2Var.z3(i16 == 1, false);
                        boolean z5 = i1 == ((vh7) ri7Var.r.f.get(i)).i1();
                        xh7 xh7Var3 = ri7Var.r;
                        boolean z6 = xh7Var3.g.get(((vh7) xh7Var3.f.get(i)).i1(), false);
                        wf2Var.B3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) pp9Var.a;
                xk8 xk8Var = (xk8) obj;
                textView2.setText((CharSequence) xk8Var.f.get(i));
                textView2.setTextColor(i == xk8Var.d ? xk8Var.I : xk8Var.H);
                break;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                nt ntVar = new nt(context);
                Paint paint = new Paint(1);
                ntVar.a = paint;
                Paint paint2 = new Paint(1);
                ntVar.b = paint2;
                ntVar.setOrientation(1);
                ntVar.setWillNotDraw(false);
                mt mtVar = new mt(context);
                ntVar.c = mtVar;
                mtVar.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                ntVar.addView(mtVar, tzg.r(58, 58, 1));
                TextView textView = new TextView(context);
                ntVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(ord.v0(null, ord.A6, false));
                ntVar.addView(textView, tzg.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, an.M(0.5f)));
                paint2.setColor(-1);
                return new yn9(ntVar);
            case 1:
                ce0 ce0Var = (ce0) obj;
                return new yn9(new de0(ce0Var.n3, ce0Var.getContext()));
            case 2:
                return new yn9(new fb1((ib1) obj, viewGroup.getContext()));
            case 3:
                return new yn9(((o92) obj).P);
            case 4:
                return new yn9(new wb((byte) 7, ((jb2) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                ri7 ri7Var = (ri7) obj;
                xi7 xi7Var = ri7Var.g0;
                pi7 pi7Var = new pi7(this, context2, xi7Var.x, ri7Var.N, xi7Var.J);
                pi7Var.setClipChildren(false);
                pi7Var.setClipToPadding(false);
                pi7Var.setDelegate(new qi7(this));
                return new yn9(pi7Var);
            default:
                pj6 pj6Var = new pj6(viewGroup.getContext(), null);
                pj6Var.setGravity(17);
                pj6Var.setTypeface(an.o());
                pj6Var.setTextSize(1, 14.0f);
                pj6Var.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
                pj6Var.setEllipsize(TextUtils.TruncateAt.END);
                pj6Var.setSingleLine();
                pj6Var.setMaxLines(1);
                pj6Var.setLayoutParams(new bp9(-2, an.M(28.0f)));
                m6h.b(pj6Var, 0.075f, 1.4f);
                return new yn9(pj6Var);
        }
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                ri7 ri7Var = (ri7) this.d;
                li7 li7Var = ri7Var.e;
                xi7 xi7Var = ri7Var.g0;
                if (ri7Var.r != null && (i = ri7Var.a) != 1) {
                    View view = pp9Var.a;
                    if (view instanceof wf2) {
                        wf2 wf2Var = (wf2) view;
                        if (i != 0) {
                            wf2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            qh7 c = ri7Var.c(wf2Var.getMessageObject());
                            wf2Var.setDrawSelectionBackground(c == null);
                            wf2Var.B3(true, c == null, false);
                            zh7 zh7Var = xi7Var.d;
                            if (!zh7Var.i && zh7Var.d != null && ri7Var.d(wf2Var)) {
                                vh7 messageObject = wf2Var.getMessageObject();
                                zh7 zh7Var2 = xi7Var.d;
                                gx1 gx1Var = zh7Var2.d;
                                if (gx1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = zh7Var2.e) < 0 || zh7Var2.f <= i2)) {
                                    String str = gx1Var.i;
                                    int[] f = str == null ? null : q2a.f(messageObject, str, gx1Var.o);
                                    zh7 zh7Var3 = xi7Var.d;
                                    if (f != null) {
                                        zh7Var3.e = f[0];
                                        zh7Var3.f = f[1];
                                    } else {
                                        zh7Var3.e = 0;
                                        zh7Var3.f = Math.min(kq7.w1(xi7Var.x).r4.e2.f(), gx1.d(messageObject));
                                    }
                                }
                            }
                            zh7 zh7Var4 = xi7Var.d;
                            if (!zh7Var4.i && zh7Var4.d != null && zh7Var4.e >= 0 && ri7Var.d(wf2Var) && !li7Var.w()) {
                                zh7 zh7Var5 = xi7Var.d;
                                li7Var.Z(wf2Var, zh7Var5.e, zh7Var5.f);
                                if (ri7Var.f0) {
                                    ri7Var.P = D(wf2Var, xi7Var.d.e, false);
                                    ri7Var.Q = D(wf2Var, xi7Var.d.f, true);
                                    ri7Var.R = true;
                                    ri7Var.f0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(pp9 pp9Var, int i) {
    }

    private final void F(pp9 pp9Var, int i) {
    }
}
