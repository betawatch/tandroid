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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jt extends un9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jt(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(vf2 vf2Var, int i, boolean z) {
        int v;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        fh7 fh7Var;
        if (vf2Var != null) {
            cg2 cg2Var = vf2Var.Hb;
            hh7 messageObject = vf2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    vf2Var.h3(true);
                    n1a n1aVar = messageObject.z2;
                    ArrayList arrayList2 = n1aVar.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) n1aVar.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((rod) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((rod) arrayList2.get(size)).getY() + vf2Var.x0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.g1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (fh7Var = vf2Var.s3) == null) {
                        vf2Var.h3(true);
                        int i2 = vf2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        v = vf2Var.y1 ? dd9.v(10.0f, vf2Var.Z1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) vf2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = fh7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            eh7 eh7Var = (eh7) arrayList.get(i3);
                            StaticLayout staticLayout = eh7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = eh7Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (eh7Var.r(arrayList, cg2Var) + eh7Var.f + eh7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - eh7Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + eh7Var.r(arrayList, cg2Var) + v + eh7Var.f;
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

    @Override // un9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ot) obj).i3.size();
            case 1:
                return ((ce0) obj).i3.size() + 1;
            case 2:
                return ((hb1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                jh7 jh7Var = ((di7) obj).r;
                if (jh7Var == null) {
                    return 0;
                }
                return jh7Var.f.size();
            default:
                return ((wj8) obj).f.size();
        }
    }

    @Override // un9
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
                hb1 hb1Var = (hb1) obj;
                return ((hb1Var.M - (i / 12)) * 100) + (hb1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // un9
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
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], bqd, drd] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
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
                nt ntVar = (nt) qo9Var.a;
                bf6 bf6Var = (bf6) ((ot) obj).i3.get(i);
                int i5 = nt.h;
                mt mtVar = ntVar.c;
                int i6 = bf6Var.b;
                int i7 = bf6Var.d;
                mtVar.setImageResource(i6);
                TextView textView = ntVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!bf6Var.e || aee.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(oo6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(oo6.M0(i7, null)));
                    gr2 gr2Var = new gr2(R.drawable.msg_mini_premiumlock, 0);
                    gr2Var.n = 1;
                    gr2Var.c(an.M(13.0f));
                    spannableString.setSpan(gr2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = an.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                ntVar.b(eyg.a(bf6Var), false);
                int M = an.M(18.0f);
                int i8 = fqd.c6;
                hrd.R(mtVar, fqd.h0(M, M, M, M, 0, fqd.v0(r12, i8, false), -16777216), r12, hrd.M(i8), r12);
                mtVar.setForeground(bf6Var.c);
                break;
            case 1:
                ce0 ce0Var = (ce0) obj;
                ge0 ge0Var = ce0Var.n3;
                ArrayList arrayList = ce0Var.i3;
                de0 de0Var = (de0) qo9Var.a;
                if (qo9Var.f != 0) {
                    de0Var.d = true;
                    i2 = ((e) ge0Var).currentAccount;
                    boolean z3 = !aee.h(i2).p();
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
                        if (!aee.h(i3).p()) {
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
                eb1 eb1Var = (eb1) qo9Var.a;
                hb1 hb1Var = (hb1) obj;
                int i9 = hb1Var.M - (i / 12);
                int i10 = hb1Var.N - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = eb1Var.b;
                SparseArray sparseArray2 = (SparseArray) hb1Var.W.get((i9 * 100) + i10);
                hb1 hb1Var2 = eb1Var.y;
                boolean z4 = (i9 == eb1Var.b && i10 == eb1Var.c) ? false : true;
                eb1Var.b = i9;
                eb1Var.c = i10;
                eb1Var.n = sparseArray2;
                if (z4 && eb1Var.r != null) {
                    for (int i12 = 0; i12 < eb1Var.r.size(); i12++) {
                        ((ImageReceiver) eb1Var.r.valueAt(i12)).J();
                        ((ImageReceiver) eb1Var.r.valueAt(i12)).o0(null);
                    }
                    eb1Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (eb1Var.r == null) {
                        eb1Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (eb1Var.r.get(keyAt, r4) == null && ((fb1) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.o0(eb1Var);
                            hh7 hh7Var = ((fb1) sparseArray2.get(keyAt)).a;
                            if (hh7Var != null) {
                                boolean C2 = hh7Var.C2();
                                if (hh7.X4(hh7Var.k)) {
                                    TLRPC.Document I0 = hh7Var.I0();
                                    TLRPC.PhotoSize y = gk4.y(I0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize y2 = gk4.y(I0.thumbs, q28.q5, false, r4, false);
                                    if (y == y2) {
                                        y2 = r4;
                                    }
                                    if (y != null) {
                                        if (hh7Var.I1 != null) {
                                            imageReceiver.c0(mz5.c(y2, I0), C2 ? "5_5_b" : "44_44", hh7Var.I1, null, hh7Var, 0);
                                        } else {
                                            imageReceiver.a0(mz5.c(y2, I0), C2 ? "5_5_b" : "44_44", mz5.c(y, I0), "b", null, hh7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = hh7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !hh7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize y3 = gk4.y(hh7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize y4 = gk4.y(hh7Var.p0, q28.q5, false, y3, false);
                                        if (!hh7Var.z0) {
                                            i4 = ((e) hb1Var2).currentAccount;
                                            if (!bx3.q(i4).d(hh7Var)) {
                                                BitmapDrawable bitmapDrawable2 = hh7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.c0(null, null, bitmapDrawable2, null, hh7Var, 0);
                                                } else {
                                                    imageReceiver.a0(null, null, mz5.f(y3, hh7Var.n0), "b", null, hh7Var, 0);
                                                }
                                            }
                                        }
                                        if (y4 == y3) {
                                            y3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = hh7Var.I1;
                                        TLObject tLObject = hh7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            mz5 f = mz5.f(y4, tLObject);
                                            String str = C2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = hh7Var.I1;
                                            if (y4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = y4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Y(f, str, null, null, bitmapDrawable, r19, null, hh7Var, hh7.f6(hh7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Y(mz5.f(y4, tLObject), C2 ? "5_5_b" : "44_44", mz5.f(y3, hh7Var.n0), "b", null, y4 != null ? y4.size : 0L, null, hh7Var, hh7.f6(hh7Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.p0(an.M(22.0f));
                                eb1Var.r.put(keyAt, imageReceiver);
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
                eb1Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                eb1Var.e = (calendar.get(7) + 6) % 7;
                eb1Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = eb1Var.d + eb1Var.e;
                eb1Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                eb1Var.a.l(oo6.e0(calendar.getTimeInMillis() / 1000, true), false);
                hb1Var2.J0(eb1Var, false);
                eb1Var.c(hb1Var.T, hb1Var.U);
                eb1Var.b(1.0f);
                hb1Var.J0(eb1Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                di7 di7Var = (di7) obj;
                cw cwVar = di7Var.f;
                int i16 = di7Var.a;
                jh7 jh7Var = di7Var.r;
                if (jh7Var != null && qo9Var.f == 0) {
                    vf2 vf2Var = (vf2) qo9Var.a;
                    vf2Var.setInvalidateSpoilersParent(jh7Var.i);
                    vf2Var.P3(cwVar.getMeasuredWidth(), cwVar.getMeasuredHeight());
                    int i1 = vf2Var.getMessageObject() != null ? vf2Var.getMessageObject().i1() : 0;
                    if (i16 == 2) {
                        di7Var.g0.d.b((hh7) di7Var.r.f.get(i));
                    }
                    hh7 hh7Var2 = (hh7) di7Var.r.f.get(i);
                    jh7 jh7Var2 = di7Var.r;
                    vf2Var.M3(hh7Var2, (ch7) jh7Var2.d.get(((hh7) jh7Var2.f.get(i)).g1()), true, true, false);
                    if (i16 == 1) {
                        vf2Var.setDelegate(new gph((byte) 22));
                    }
                    if (di7Var.r.f.size() > 1) {
                        vf2Var.z3(i16 == 1, false);
                        boolean z5 = i1 == ((hh7) di7Var.r.f.get(i)).i1();
                        jh7 jh7Var3 = di7Var.r;
                        boolean z6 = jh7Var3.g.get(((hh7) jh7Var3.f.get(i)).i1(), false);
                        vf2Var.B3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) qo9Var.a;
                wj8 wj8Var = (wj8) obj;
                textView2.setText((CharSequence) wj8Var.f.get(i));
                textView2.setTextColor(i == wj8Var.d ? wj8Var.I : wj8Var.H);
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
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
                ntVar.addView(mtVar, hyg.r(58, 58, 1));
                TextView textView = new TextView(context);
                ntVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(fqd.v0(null, fqd.A6, false));
                ntVar.addView(textView, hyg.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, an.M(0.5f)));
                paint2.setColor(-1);
                return new zm9(ntVar);
            case 1:
                ce0 ce0Var = (ce0) obj;
                return new zm9(new de0(ce0Var.n3, ce0Var.getContext()));
            case 2:
                return new zm9(new eb1((hb1) obj, viewGroup.getContext()));
            case 3:
                return new zm9(((n92) obj).P);
            case 4:
                return new zm9(new wb((byte) 7, ((ib2) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                di7 di7Var = (di7) obj;
                ji7 ji7Var = di7Var.g0;
                bi7 bi7Var = new bi7(this, context2, ji7Var.x, di7Var.N, ji7Var.J);
                bi7Var.setClipChildren(false);
                bi7Var.setClipToPadding(false);
                bi7Var.setDelegate(new ci7(this));
                return new zm9(bi7Var);
            default:
                nj6 nj6Var = new nj6(viewGroup.getContext(), null);
                nj6Var.setGravity(17);
                nj6Var.setTypeface(an.o());
                nj6Var.setTextSize(1, 14.0f);
                nj6Var.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
                nj6Var.setEllipsize(TextUtils.TruncateAt.END);
                nj6Var.setSingleLine();
                nj6Var.setMaxLines(1);
                nj6Var.setLayoutParams(new co9(-2, an.M(28.0f)));
                y4h.b(nj6Var, 0.075f, 1.4f);
                return new zm9(nj6Var);
        }
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                di7 di7Var = (di7) this.d;
                xh7 xh7Var = di7Var.e;
                ji7 ji7Var = di7Var.g0;
                if (di7Var.r != null && (i = di7Var.a) != 1) {
                    View view = qo9Var.a;
                    if (view instanceof vf2) {
                        vf2 vf2Var = (vf2) view;
                        if (i != 0) {
                            vf2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            ch7 c = di7Var.c(vf2Var.getMessageObject());
                            vf2Var.setDrawSelectionBackground(c == null);
                            vf2Var.B3(true, c == null, false);
                            lh7 lh7Var = ji7Var.d;
                            if (!lh7Var.i && lh7Var.d != null && di7Var.d(vf2Var)) {
                                hh7 messageObject = vf2Var.getMessageObject();
                                lh7 lh7Var2 = ji7Var.d;
                                fx1 fx1Var = lh7Var2.d;
                                if (fx1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = lh7Var2.e) < 0 || lh7Var2.f <= i2)) {
                                    String str = fx1Var.i;
                                    int[] f = str == null ? null : r1a.f(messageObject, str, fx1Var.o);
                                    lh7 lh7Var3 = ji7Var.d;
                                    if (f != null) {
                                        lh7Var3.e = f[0];
                                        lh7Var3.f = f[1];
                                    } else {
                                        lh7Var3.e = 0;
                                        lh7Var3.f = Math.min(wp7.w1(ji7Var.x).r4.d2.f(), fx1.d(messageObject));
                                    }
                                }
                            }
                            lh7 lh7Var4 = ji7Var.d;
                            if (!lh7Var4.i && lh7Var4.d != null && lh7Var4.e >= 0 && di7Var.d(vf2Var) && !xh7Var.w()) {
                                lh7 lh7Var5 = ji7Var.d;
                                xh7Var.Z(vf2Var, lh7Var5.e, lh7Var5.f);
                                if (di7Var.f0) {
                                    di7Var.P = D(vf2Var, ji7Var.d.e, false);
                                    di7Var.Q = D(vf2Var, ji7Var.d.f, true);
                                    di7Var.R = true;
                                    di7Var.f0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(qo9 qo9Var, int i) {
    }

    private final void F(qo9 qo9Var, int i) {
    }
}
