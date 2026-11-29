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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class js extends aa9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ js(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(bd2 bd2Var, int i, boolean z) {
        int w;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        q67 q67Var;
        if (bd2Var != null) {
            id2 id2Var = bd2Var.vb;
            s67 messageObject = bd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    bd2Var.V2(true);
                    zn9 zn9Var = messageObject.y2;
                    ArrayList arrayList2 = zn9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) zn9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((mpb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((mpb) arrayList2.get(size)).getY() + bd2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.c1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (q67Var = bd2Var.m3) == null) {
                        bd2Var.V2(true);
                        int i2 = bd2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        w = bd2Var.v1 ? mk9.w(10.0f, bd2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        w = (int) bd2Var.t3;
                        charSequence = messageObject.z;
                        arrayList = q67Var.e;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            p67 p67Var = (p67) arrayList.get(i3);
                            StaticLayout staticLayout = p67Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = p67Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = w + ((int) (p67Var.p(arrayList, id2Var) + p67Var.f + p67Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - p67Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + p67Var.p(arrayList, id2Var) + w + p67Var.f;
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

    @Override // aa9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((os) obj).f3.size();
            case 1:
                return ((kc0) obj).f3.size() + 1;
            case 2:
                return ((m91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                u67 u67Var = ((n77) obj).r;
                if (u67Var == null) {
                    return 0;
                }
                return u67Var.f.size();
            default:
                return ((o68) obj).f.size();
        }
    }

    @Override // aa9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((kc0) obj).f3.size()) {
                    return 1L;
                }
                return ((jc0) r3.get(i)).a;
            case 2:
                m91 m91Var = (m91) obj;
                return ((m91Var.J - (i / 12)) * 100) + (m91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // aa9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((kc0) this.d).f3.size() ? 1 : 0;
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
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], wqb, wrb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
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
                ns nsVar = (ns) xa9Var.a;
                d46 d46Var = (d46) ((os) obj).f3.get(i);
                int i5 = ns.h;
                ms msVar = nsVar.c;
                int i6 = d46Var.b;
                int i7 = d46Var.d;
                msVar.setImageResource(i6);
                TextView textView = nsVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!d46Var.e || aec.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(nd6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(nd6.M0(i7, null)));
                    do2 do2Var = new do2(R.drawable.msg_mini_premiumlock, 0);
                    do2Var.n = 1;
                    do2Var.c(hm.L(13.0f));
                    spannableString.setSpan(do2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = hm.L(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                nsVar.b(cve.a(d46Var), false);
                int L = hm.L(18.0f);
                int i8 = brb.i6;
                asb.R(msVar, brb.i0(L, L, L, L, 0, brb.w0(r12, i8, false), -16777216), r12, asb.M(i8), r12);
                msVar.setForeground(d46Var.c);
                break;
            case 1:
                kc0 kc0Var = (kc0) obj;
                oc0 oc0Var = kc0Var.k3;
                ArrayList arrayList = kc0Var.f3;
                lc0 lc0Var = (lc0) xa9Var.a;
                if (xa9Var.f != 0) {
                    lc0Var.d = true;
                    i2 = ((e) oc0Var).currentAccount;
                    boolean z3 = !aec.h(i2).p();
                    if (lc0Var.w != z3) {
                        lc0Var.w = z3;
                        lc0Var.invalidate();
                    }
                    lc0Var.a = kc0Var.j3;
                    z = kc0Var.h3 == 1;
                    if (lc0Var.c != z) {
                        lc0Var.c = z;
                        lc0Var.invalidate();
                        break;
                    }
                } else {
                    lc0Var.d = false;
                    jc0 jc0Var = (jc0) arrayList.get(i);
                    if (jc0Var.b) {
                        i3 = ((e) oc0Var).currentAccount;
                        if (!aec.h(i3).p()) {
                            z2 = true;
                            if (lc0Var.w != z2) {
                                lc0Var.w = z2;
                                lc0Var.invalidate();
                            }
                            lc0Var.a = jc0Var;
                            z = kc0Var.h3 == ((jc0) arrayList.get(i)).a;
                            if (lc0Var.c == z) {
                                lc0Var.c = z;
                                lc0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (lc0Var.w != z2) {
                    }
                    lc0Var.a = jc0Var;
                    if (kc0Var.h3 == ((jc0) arrayList.get(i)).a) {
                    }
                    if (lc0Var.c == z) {
                    }
                }
                break;
            case 2:
                j91 j91Var = (j91) xa9Var.a;
                m91 m91Var = (m91) obj;
                int i9 = m91Var.J - (i / 12);
                int i10 = m91Var.K - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = j91Var.b;
                SparseArray sparseArray2 = (SparseArray) m91Var.T.get((i9 * 100) + i10);
                m91 m91Var2 = j91Var.y;
                boolean z4 = (i9 == j91Var.b && i10 == j91Var.c) ? false : true;
                j91Var.b = i9;
                j91Var.c = i10;
                j91Var.n = sparseArray2;
                if (z4 && j91Var.r != null) {
                    for (int i12 = 0; i12 < j91Var.r.size(); i12++) {
                        ((ImageReceiver) j91Var.r.valueAt(i12)).K();
                        ((ImageReceiver) j91Var.r.valueAt(i12)).p0(null);
                    }
                    j91Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (j91Var.r == null) {
                        j91Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (j91Var.r.get(keyAt, r4) == null && ((k91) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.p0(j91Var);
                            s67 s67Var = ((k91) sparseArray2.get(keyAt)).a;
                            if (s67Var != null) {
                                boolean t2 = s67Var.t2();
                                if (s67.K4(s67Var.k)) {
                                    TLRPC.Document F0 = s67Var.F0();
                                    TLRPC.PhotoSize w = ad4.w(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize w2 = ad4.w(F0.thumbs, op7.q5, false, r4, false);
                                    if (w == w2) {
                                        w2 = r4;
                                    }
                                    if (w != null) {
                                        if (s67Var.I1 != null) {
                                            imageReceiver.d0(ep5.c(w2, F0), t2 ? "5_5_b" : "44_44", s67Var.I1, null, s67Var, 0);
                                        } else {
                                            imageReceiver.b0(ep5.c(w2, F0), t2 ? "5_5_b" : "44_44", ep5.c(w, F0), "b", null, s67Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = s67Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !s67Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize w3 = ad4.w(s67Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize w4 = ad4.w(s67Var.p0, op7.q5, false, w3, false);
                                        if (!s67Var.z0) {
                                            i4 = ((e) m91Var2).currentAccount;
                                            if (!sr3.q(i4).d(s67Var)) {
                                                BitmapDrawable bitmapDrawable2 = s67Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, s67Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, ep5.f(w3, s67Var.n0), "b", null, s67Var, 0);
                                                }
                                            }
                                        }
                                        if (w4 == w3) {
                                            w3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = s67Var.I1;
                                        TLObject tLObject = s67Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            ep5 f = ep5.f(w4, tLObject);
                                            String str = t2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = s67Var.I1;
                                            if (w4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = w4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, s67Var, s67.Q5(s67Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(ep5.f(w4, tLObject), t2 ? "5_5_b" : "44_44", ep5.f(w3, s67Var.n0), "b", null, w4 != null ? w4.size : 0L, null, s67Var, s67.Q5(s67Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.q0(hm.L(22.0f));
                                j91Var.r.put(keyAt, imageReceiver);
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
                j91Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                j91Var.e = (calendar.get(7) + 6) % 7;
                j91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = j91Var.d + j91Var.e;
                j91Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                j91Var.a.l(nd6.e0(calendar.getTimeInMillis() / 1000, true), false);
                m91Var2.B0(j91Var, false);
                j91Var.c(m91Var.Q, m91Var.R);
                j91Var.b(1.0f);
                m91Var.B0(j91Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                n77 n77Var = (n77) obj;
                fv fvVar = n77Var.f;
                int i16 = n77Var.a;
                u67 u67Var = n77Var.r;
                if (u67Var != null && xa9Var.f == 0) {
                    bd2 bd2Var = (bd2) xa9Var.a;
                    bd2Var.setInvalidateSpoilersParent(u67Var.i);
                    bd2Var.B3(fvVar.getMeasuredWidth(), fvVar.getMeasuredHeight());
                    int e1 = bd2Var.getMessageObject() != null ? bd2Var.getMessageObject().e1() : 0;
                    if (i16 == 2) {
                        n77Var.d0.d.b((s67) n77Var.r.f.get(i));
                    }
                    s67 s67Var2 = (s67) n77Var.r.f.get(i);
                    u67 u67Var2 = n77Var.r;
                    bd2Var.z3(s67Var2, (n67) u67Var2.d.get(((s67) u67Var2.f.get(i)).c1()), true, true, false, false);
                    if (i16 == 1) {
                        bd2Var.setDelegate(new yk2((byte) 22));
                    }
                    if (n77Var.r.f.size() > 1) {
                        bd2Var.m3(i16 == 1, false);
                        boolean z5 = e1 == ((s67) n77Var.r.f.get(i)).e1();
                        u67 u67Var3 = n77Var.r;
                        boolean z6 = u67Var3.g.get(((s67) u67Var3.f.get(i)).e1(), false);
                        bd2Var.o3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) xa9Var.a;
                o68 o68Var = (o68) obj;
                textView2.setText((CharSequence) o68Var.f.get(i));
                textView2.setTextColor(i == o68Var.d ? o68Var.F : o68Var.E);
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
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
                msVar.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
                nsVar.addView(msVar, dve.r(58, 58, 1));
                TextView textView = new TextView(context);
                nsVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(brb.w0(null, brb.G6, false));
                nsVar.addView(textView, dve.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, hm.L(0.5f)));
                paint2.setColor(-1);
                return new e99(nsVar);
            case 1:
                kc0 kc0Var = (kc0) obj;
                return new e99(new lc0(kc0Var.k3, kc0Var.getContext()));
            case 2:
                return new e99(new j91((m91) obj, viewGroup.getContext()));
            case 3:
                return new e99(((f72) obj).w);
            case 4:
                return new e99(new tb((byte) 7, ((z82) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                n77 n77Var = (n77) obj;
                t77 t77Var = n77Var.d0;
                l77 l77Var = new l77(this, context2, t77Var.x, n77Var.K, t77Var.G);
                l77Var.setClipChildren(false);
                l77Var.setClipToPadding(false);
                l77Var.setDelegate(new m77(this));
                return new e99(l77Var);
            default:
                n86 n86Var = new n86(viewGroup.getContext(), null);
                n86Var.setGravity(17);
                n86Var.setTypeface(hm.o());
                n86Var.setTextSize(1, 14.0f);
                n86Var.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
                n86Var.setEllipsize(TextUtils.TruncateAt.END);
                n86Var.setSingleLine();
                n86Var.setMaxLines(1);
                n86Var.setLayoutParams(new ja9(-2, hm.L(28.0f)));
                s1f.b(n86Var, 0.075f, 1.4f);
                return new e99(n86Var);
        }
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                n77 n77Var = (n77) this.d;
                h77 h77Var = n77Var.e;
                t77 t77Var = n77Var.d0;
                if (n77Var.r != null && (i = n77Var.a) != 1) {
                    View view = xa9Var.a;
                    if (view instanceof bd2) {
                        bd2 bd2Var = (bd2) view;
                        if (i != 0) {
                            bd2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            n67 c = n77Var.c(bd2Var.getMessageObject());
                            bd2Var.setDrawSelectionBackground(c == null);
                            bd2Var.o3(true, c == null, false);
                            w67 w67Var = t77Var.d;
                            if (!w67Var.i && w67Var.d != null && n77Var.d(bd2Var)) {
                                s67 messageObject = bd2Var.getMessageObject();
                                w67 w67Var2 = t77Var.d;
                                ov1 ov1Var = w67Var2.d;
                                if (ov1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = w67Var2.e) < 0 || w67Var2.f <= i2)) {
                                    String str = ov1Var.i;
                                    int[] f = str == null ? null : do9.f(messageObject, str, ov1Var.o);
                                    w67 w67Var3 = t77Var.d;
                                    if (f != null) {
                                        w67Var3.e = f[0];
                                        w67Var3.f = f[1];
                                    } else {
                                        w67Var3.e = 0;
                                        w67Var3.f = Math.min(ye7.t1(t77Var.x).m4.V1.f(), ov1.d(messageObject));
                                    }
                                }
                            }
                            w67 w67Var4 = t77Var.d;
                            if (!w67Var4.i && w67Var4.d != null && w67Var4.e >= 0 && n77Var.d(bd2Var) && !h77Var.w()) {
                                w67 w67Var5 = t77Var.d;
                                h77Var.Z(bd2Var, w67Var5.e, w67Var5.f);
                                if (n77Var.c0) {
                                    n77Var.M = D(bd2Var, t77Var.d.e, false);
                                    n77Var.N = D(bd2Var, t77Var.d.f, true);
                                    n77Var.O = true;
                                    n77Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(xa9 xa9Var, int i) {
    }

    private final void F(xa9 xa9Var, int i) {
    }
}
