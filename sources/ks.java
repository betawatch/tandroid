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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ks extends gn9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ks(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(bf2 bf2Var, int i, boolean z) {
        int w;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        sg7 sg7Var;
        if (bf2Var != null) {
            if2 if2Var = bf2Var.Hb;
            ug7 messageObject = bf2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    bf2Var.Y2(true);
                    d1a d1aVar = messageObject.y2;
                    ArrayList arrayList2 = d1aVar.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) d1aVar.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((u4c) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((u4c) arrayList2.get(size)).getY() + bf2Var.x0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.d1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (sg7Var = bf2Var.s3) == null) {
                        bf2Var.Y2(true);
                        int i2 = bf2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        w = bf2Var.y1 ? le9.w(10.0f, bf2Var.Z1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        w = (int) bf2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = sg7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            rg7 rg7Var = (rg7) arrayList.get(i3);
                            StaticLayout staticLayout = rg7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = rg7Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = w + ((int) (rg7Var.r(arrayList, if2Var) + rg7Var.f + rg7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - rg7Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + rg7Var.r(arrayList, if2Var) + w + rg7Var.f;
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

    @Override // gn9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ps) obj).j3.size();
            case 1:
                return ((ed0) obj).j3.size() + 1;
            case 2:
                return ((pa1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                wg7 wg7Var = ((ph7) obj).r;
                if (wg7Var == null) {
                    return 0;
                }
                return wg7Var.f.size();
            default:
                return ((pj8) obj).f.size();
        }
    }

    @Override // gn9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((ed0) obj).j3.size()) {
                    return 1L;
                }
                return ((dd0) r3.get(i)).a;
            case 2:
                pa1 pa1Var = (pa1) obj;
                return ((pa1Var.M - (i / 12)) * 100) + (pa1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // gn9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((ed0) this.d).j3.size() ? 1 : 0;
            case 5:
                return 0;
            default:
                return super.d(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0377  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], f6c, i7c] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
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
                os osVar = (os) co9Var.a;
                ce6 ce6Var = (ce6) ((ps) obj).j3.get(i);
                int i5 = os.h;
                ns nsVar = osVar.c;
                int i6 = ce6Var.b;
                int i7 = ce6Var.d;
                nsVar.setImageResource(i6);
                TextView textView = osVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!ce6Var.e || ztc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(on6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(on6.M0(i7, null)));
                    mq2 mq2Var = new mq2(R.drawable.msg_mini_premiumlock, 0);
                    mq2Var.n = 1;
                    mq2Var.c(cm.M(13.0f));
                    spannableString.setSpan(mq2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = cm.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                osVar.b(ydf.a(ce6Var), false);
                int M = cm.M(18.0f);
                int i8 = j6c.c6;
                m7c.R(nsVar, j6c.g0(M, M, M, M, 0, j6c.v0(r12, i8, false), -16777216), r12, m7c.M(i8), r12);
                nsVar.setForeground(ce6Var.c);
                break;
            case 1:
                ed0 ed0Var = (ed0) obj;
                id0 id0Var = ed0Var.o3;
                ArrayList arrayList = ed0Var.j3;
                fd0 fd0Var = (fd0) co9Var.a;
                if (co9Var.f != 0) {
                    fd0Var.d = true;
                    i2 = ((e) id0Var).currentAccount;
                    boolean z3 = !ztc.h(i2).p();
                    if (fd0Var.w != z3) {
                        fd0Var.w = z3;
                        fd0Var.invalidate();
                    }
                    fd0Var.a = ed0Var.n3;
                    z = ed0Var.l3 == 1;
                    if (fd0Var.c != z) {
                        fd0Var.c = z;
                        fd0Var.invalidate();
                        break;
                    }
                } else {
                    fd0Var.d = false;
                    dd0 dd0Var = (dd0) arrayList.get(i);
                    if (dd0Var.b) {
                        i3 = ((e) id0Var).currentAccount;
                        if (!ztc.h(i3).p()) {
                            z2 = true;
                            if (fd0Var.w != z2) {
                                fd0Var.w = z2;
                                fd0Var.invalidate();
                            }
                            fd0Var.a = dd0Var;
                            z = ed0Var.l3 == ((dd0) arrayList.get(i)).a;
                            if (fd0Var.c == z) {
                                fd0Var.c = z;
                                fd0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (fd0Var.w != z2) {
                    }
                    fd0Var.a = dd0Var;
                    if (ed0Var.l3 == ((dd0) arrayList.get(i)).a) {
                    }
                    if (fd0Var.c == z) {
                    }
                }
                break;
            case 2:
                ma1 ma1Var = (ma1) co9Var.a;
                pa1 pa1Var = (pa1) obj;
                int i9 = pa1Var.M - (i / 12);
                int i10 = pa1Var.N - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = ma1Var.b;
                SparseArray sparseArray2 = (SparseArray) pa1Var.W.get((i9 * 100) + i10);
                pa1 pa1Var2 = ma1Var.y;
                boolean z4 = (i9 == ma1Var.b && i10 == ma1Var.c) ? false : true;
                ma1Var.b = i9;
                ma1Var.c = i10;
                ma1Var.n = sparseArray2;
                if (z4 && ma1Var.r != null) {
                    for (int i12 = 0; i12 < ma1Var.r.size(); i12++) {
                        ((ImageReceiver) ma1Var.r.valueAt(i12)).J();
                        ((ImageReceiver) ma1Var.r.valueAt(i12)).o0(null);
                    }
                    ma1Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (ma1Var.r == null) {
                        ma1Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (ma1Var.r.get(keyAt, r4) == null && ((na1) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.o0(ma1Var);
                            ug7 ug7Var = ((na1) sparseArray2.get(keyAt)).a;
                            if (ug7Var != null) {
                                boolean x2 = ug7Var.x2();
                                if (ug7.Q4(ug7Var.k)) {
                                    TLRPC.Document F0 = ug7Var.F0();
                                    TLRPC.PhotoSize x = kj4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x3 = kj4.x(F0.thumbs, v18.q5, false, r4, false);
                                    if (x == x3) {
                                        x3 = r4;
                                    }
                                    if (x != null) {
                                        if (ug7Var.I1 != null) {
                                            imageReceiver.c0(qy5.c(x3, F0), x2 ? "5_5_b" : "44_44", ug7Var.I1, null, ug7Var, 0);
                                        } else {
                                            imageReceiver.a0(qy5.c(x3, F0), x2 ? "5_5_b" : "44_44", qy5.c(x, F0), "b", null, ug7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = ug7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !ug7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x4 = kj4.x(ug7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x5 = kj4.x(ug7Var.p0, v18.q5, false, x4, false);
                                        if (!ug7Var.z0) {
                                            i4 = ((e) pa1Var2).currentAccount;
                                            if (!bw3.q(i4).d(ug7Var)) {
                                                BitmapDrawable bitmapDrawable2 = ug7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.c0(null, null, bitmapDrawable2, null, ug7Var, 0);
                                                } else {
                                                    imageReceiver.a0(null, null, qy5.f(x4, ug7Var.n0), "b", null, ug7Var, 0);
                                                }
                                            }
                                        }
                                        if (x5 == x4) {
                                            x4 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = ug7Var.I1;
                                        TLObject tLObject = ug7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            qy5 f = qy5.f(x5, tLObject);
                                            String str = x2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = ug7Var.I1;
                                            if (x5 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x5.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Y(f, str, null, null, bitmapDrawable, r19, null, ug7Var, ug7.Y5(ug7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Y(qy5.f(x5, tLObject), x2 ? "5_5_b" : "44_44", qy5.f(x4, ug7Var.n0), "b", null, x5 != null ? x5.size : 0L, null, ug7Var, ug7.Y5(ug7Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.p0(cm.M(22.0f));
                                ma1Var.r.put(keyAt, imageReceiver);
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
                ma1Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                ma1Var.e = (calendar.get(7) + 6) % 7;
                ma1Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = ma1Var.d + ma1Var.e;
                ma1Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                ma1Var.a.l(on6.e0(calendar.getTimeInMillis() / 1000, true), false);
                pa1Var2.J0(ma1Var, false);
                ma1Var.c(pa1Var.T, pa1Var.U);
                ma1Var.b(1.0f);
                pa1Var.J0(ma1Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                ph7 ph7Var = (ph7) obj;
                ev evVar = ph7Var.f;
                int i16 = ph7Var.a;
                wg7 wg7Var = ph7Var.r;
                if (wg7Var != null && co9Var.f == 0) {
                    bf2 bf2Var = (bf2) co9Var.a;
                    bf2Var.setInvalidateSpoilersParent(wg7Var.i);
                    bf2Var.F3(evVar.getMeasuredWidth(), evVar.getMeasuredHeight());
                    int f1 = bf2Var.getMessageObject() != null ? bf2Var.getMessageObject().f1() : 0;
                    if (i16 == 2) {
                        ph7Var.g0.d.b((ug7) ph7Var.r.f.get(i));
                    }
                    ug7 ug7Var2 = (ug7) ph7Var.r.f.get(i);
                    wg7 wg7Var2 = ph7Var.r;
                    bf2Var.D3(ug7Var2, (pg7) wg7Var2.d.get(((ug7) wg7Var2.f.get(i)).d1()), true, true, false, false);
                    if (i16 == 1) {
                        bf2Var.setDelegate(new c5g((byte) 22));
                    }
                    if (ph7Var.r.f.size() > 1) {
                        bf2Var.q3(i16 == 1, false);
                        boolean z5 = f1 == ((ug7) ph7Var.r.f.get(i)).f1();
                        wg7 wg7Var3 = ph7Var.r;
                        boolean z6 = wg7Var3.g.get(((ug7) wg7Var3.f.get(i)).f1(), false);
                        bf2Var.s3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) co9Var.a;
                pj8 pj8Var = (pj8) obj;
                textView2.setText((CharSequence) pj8Var.f.get(i));
                textView2.setTextColor(i == pj8Var.d ? pj8Var.I : pj8Var.H);
                break;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                os osVar = new os(context);
                Paint paint = new Paint(1);
                osVar.a = paint;
                Paint paint2 = new Paint(1);
                osVar.b = paint2;
                osVar.setOrientation(1);
                osVar.setWillNotDraw(false);
                ns nsVar = new ns(context);
                osVar.c = nsVar;
                nsVar.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
                osVar.addView(nsVar, zdf.r(58, 58, 1));
                TextView textView = new TextView(context);
                osVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(j6c.v0(null, j6c.A6, false));
                osVar.addView(textView, zdf.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, cm.M(0.5f)));
                paint2.setColor(-1);
                return new lm9(osVar);
            case 1:
                ed0 ed0Var = (ed0) obj;
                return new lm9(new fd0(ed0Var.o3, ed0Var.getContext()));
            case 2:
                return new lm9(new ma1((pa1) obj, viewGroup.getContext()));
            case 3:
                return new lm9(((y82) obj).P);
            case 4:
                return new lm9(new wb((byte) 7, ((ua2) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                ph7 ph7Var = (ph7) obj;
                vh7 vh7Var = ph7Var.g0;
                nh7 nh7Var = new nh7(this, context2, vh7Var.x, ph7Var.N, vh7Var.J);
                nh7Var.setClipChildren(false);
                nh7Var.setClipToPadding(false);
                nh7Var.setDelegate(new oh7(this));
                return new lm9(nh7Var);
            default:
                mi6 mi6Var = new mi6(viewGroup.getContext(), null);
                mi6Var.setGravity(17);
                mi6Var.setTypeface(cm.o());
                mi6Var.setTextSize(1, 14.0f);
                mi6Var.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
                mi6Var.setEllipsize(TextUtils.TruncateAt.END);
                mi6Var.setSingleLine();
                mi6Var.setMaxLines(1);
                mi6Var.setLayoutParams(new on9(-2, cm.M(28.0f)));
                nkf.b(mi6Var, 0.075f, 1.4f);
                return new lm9(mi6Var);
        }
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                ph7 ph7Var = (ph7) this.d;
                jh7 jh7Var = ph7Var.e;
                vh7 vh7Var = ph7Var.g0;
                if (ph7Var.r != null && (i = ph7Var.a) != 1) {
                    View view = co9Var.a;
                    if (view instanceof bf2) {
                        bf2 bf2Var = (bf2) view;
                        if (i != 0) {
                            bf2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            pg7 c = ph7Var.c(bf2Var.getMessageObject());
                            bf2Var.setDrawSelectionBackground(c == null);
                            bf2Var.s3(true, c == null, false);
                            yg7 yg7Var = vh7Var.d;
                            if (!yg7Var.i && yg7Var.d != null && ph7Var.d(bf2Var)) {
                                ug7 messageObject = bf2Var.getMessageObject();
                                yg7 yg7Var2 = vh7Var.d;
                                ow1 ow1Var = yg7Var2.d;
                                if (ow1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = yg7Var2.e) < 0 || yg7Var2.f <= i2)) {
                                    String str = ow1Var.i;
                                    int[] f = str == null ? null : h1a.f(messageObject, str, ow1Var.o);
                                    yg7 yg7Var3 = vh7Var.d;
                                    if (f != null) {
                                        yg7Var3.e = f[0];
                                        yg7Var3.f = f[1];
                                    } else {
                                        yg7Var3.e = 0;
                                        yg7Var3.f = Math.min(ep7.s1(vh7Var.x).q4.X1.f(), ow1.d(messageObject));
                                    }
                                }
                            }
                            yg7 yg7Var4 = vh7Var.d;
                            if (!yg7Var4.i && yg7Var4.d != null && yg7Var4.e >= 0 && ph7Var.d(bf2Var) && !jh7Var.w()) {
                                yg7 yg7Var5 = vh7Var.d;
                                jh7Var.Z(bf2Var, yg7Var5.e, yg7Var5.f);
                                if (ph7Var.f0) {
                                    ph7Var.P = D(bf2Var, vh7Var.d.e, false);
                                    ph7Var.Q = D(bf2Var, vh7Var.d.f, true);
                                    ph7Var.R = true;
                                    ph7Var.f0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(co9 co9Var, int i) {
    }

    private final void F(co9 co9Var, int i) {
    }
}
