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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jr extends xa9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jr(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(fc2 fc2Var, int i, boolean z) {
        int v;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        y67 y67Var;
        if (fc2Var != null) {
            mc2 mc2Var = fc2Var.vb;
            a77 messageObject = fc2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    fc2Var.V2(true);
                    wo9 wo9Var = messageObject.y2;
                    ArrayList arrayList2 = wo9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) wo9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((iqb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((iqb) arrayList2.get(size)).getY() + fc2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.c1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (y67Var = fc2Var.m3) == null) {
                        fc2Var.V2(true);
                        int i2 = fc2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        v = fc2Var.v1 ? jl9.v(10.0f, fc2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) fc2Var.t3;
                        charSequence = messageObject.z;
                        arrayList = y67Var.e;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            x67 x67Var = (x67) arrayList.get(i3);
                            StaticLayout staticLayout = x67Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = x67Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (x67Var.r(arrayList, mc2Var) + x67Var.f + x67Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - x67Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + x67Var.r(arrayList, mc2Var) + v + x67Var.f;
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

    @Override // xa9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((or) obj).f3.size();
            case 1:
                return ((kb0) obj).f3.size() + 1;
            case 2:
                return ((l81) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                c77 c77Var = ((v77) obj).r;
                if (c77Var == null) {
                    return 0;
                }
                return c77Var.f.size();
            default:
                return ((m78) obj).f.size();
        }
    }

    @Override // xa9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((kb0) obj).f3.size()) {
                    return 1L;
                }
                return ((jb0) r3.get(i)).a;
            case 2:
                l81 l81Var = (l81) obj;
                return ((l81Var.J - (i / 12)) * 100) + (l81Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // xa9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((kb0) this.d).f3.size() ? 1 : 0;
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
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], rsb, trb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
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
                nr nrVar = (nr) ub9Var.a;
                l46 l46Var = (l46) ((or) obj).f3.get(i);
                int i5 = nr.h;
                mr mrVar = nrVar.c;
                int i6 = l46Var.b;
                int i7 = l46Var.d;
                mrVar.setImageResource(i6);
                TextView textView = nrVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!l46Var.e || wec.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(xd6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(xd6.M0(i7, null)));
                    gn2 gn2Var = new gn2(R.drawable.msg_mini_premiumlock, 0);
                    gn2Var.n = 1;
                    gn2Var.c(hl.M(13.0f));
                    spannableString.setSpan(gn2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = hl.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                nrVar.b(kwe.a(l46Var), false);
                int M = hl.M(18.0f);
                int i8 = xrb.i6;
                vsb.R(mrVar, xrb.i0(M, M, M, M, 0, xrb.w0(r12, i8, false), -16777216), r12, vsb.M(i8), r12);
                mrVar.setForeground(l46Var.c);
                break;
            case 1:
                kb0 kb0Var = (kb0) obj;
                ob0 ob0Var = kb0Var.k3;
                ArrayList arrayList = kb0Var.f3;
                lb0 lb0Var = (lb0) ub9Var.a;
                if (ub9Var.f != 0) {
                    lb0Var.d = true;
                    i2 = ((e) ob0Var).currentAccount;
                    boolean z3 = !wec.h(i2).p();
                    if (lb0Var.w != z3) {
                        lb0Var.w = z3;
                        lb0Var.invalidate();
                    }
                    lb0Var.a = kb0Var.j3;
                    z = kb0Var.h3 == 1;
                    if (lb0Var.c != z) {
                        lb0Var.c = z;
                        lb0Var.invalidate();
                        break;
                    }
                } else {
                    lb0Var.d = false;
                    jb0 jb0Var = (jb0) arrayList.get(i);
                    if (jb0Var.b) {
                        i3 = ((e) ob0Var).currentAccount;
                        if (!wec.h(i3).p()) {
                            z2 = true;
                            if (lb0Var.w != z2) {
                                lb0Var.w = z2;
                                lb0Var.invalidate();
                            }
                            lb0Var.a = jb0Var;
                            z = kb0Var.h3 == ((jb0) arrayList.get(i)).a;
                            if (lb0Var.c == z) {
                                lb0Var.c = z;
                                lb0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (lb0Var.w != z2) {
                    }
                    lb0Var.a = jb0Var;
                    if (kb0Var.h3 == ((jb0) arrayList.get(i)).a) {
                    }
                    if (lb0Var.c == z) {
                    }
                }
                break;
            case 2:
                i81 i81Var = (i81) ub9Var.a;
                l81 l81Var = (l81) obj;
                int i9 = l81Var.J - (i / 12);
                int i10 = l81Var.K - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = i81Var.b;
                SparseArray sparseArray2 = (SparseArray) l81Var.T.get((i9 * 100) + i10);
                l81 l81Var2 = i81Var.y;
                boolean z4 = (i9 == i81Var.b && i10 == i81Var.c) ? false : true;
                i81Var.b = i9;
                i81Var.c = i10;
                i81Var.n = sparseArray2;
                if (z4 && i81Var.r != null) {
                    for (int i12 = 0; i12 < i81Var.r.size(); i12++) {
                        ((ImageReceiver) i81Var.r.valueAt(i12)).K();
                        ((ImageReceiver) i81Var.r.valueAt(i12)).p0(null);
                    }
                    i81Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (i81Var.r == null) {
                        i81Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (i81Var.r.get(keyAt, r4) == null && ((j81) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.p0(i81Var);
                            a77 a77Var = ((j81) sparseArray2.get(keyAt)).a;
                            if (a77Var != null) {
                                boolean t2 = a77Var.t2();
                                if (a77.K4(a77Var.k)) {
                                    TLRPC.Document F0 = a77Var.F0();
                                    TLRPC.PhotoSize x = zc4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = zc4.x(F0.thumbs, lq7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (a77Var.I1 != null) {
                                            imageReceiver.d0(mp5.c(x2, F0), t2 ? "5_5_b" : "44_44", a77Var.I1, null, a77Var, 0);
                                        } else {
                                            imageReceiver.b0(mp5.c(x2, F0), t2 ? "5_5_b" : "44_44", mp5.c(x, F0), "b", null, a77Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = a77Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !a77Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = zc4.x(a77Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = zc4.x(a77Var.p0, lq7.q5, false, x3, false);
                                        if (!a77Var.z0) {
                                            i4 = ((e) l81Var2).currentAccount;
                                            if (!yq3.q(i4).d(a77Var)) {
                                                BitmapDrawable bitmapDrawable2 = a77Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, a77Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, mp5.f(x3, a77Var.n0), "b", null, a77Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = a77Var.I1;
                                        TLObject tLObject = a77Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            mp5 f = mp5.f(x4, tLObject);
                                            String str = t2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = a77Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, a77Var, a77.Q5(a77Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(mp5.f(x4, tLObject), t2 ? "5_5_b" : "44_44", mp5.f(x3, a77Var.n0), "b", null, x4 != null ? x4.size : 0L, null, a77Var, a77.Q5(a77Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.q0(hl.M(22.0f));
                                i81Var.r.put(keyAt, imageReceiver);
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
                i81Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                i81Var.e = (calendar.get(7) + 6) % 7;
                i81Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = i81Var.d + i81Var.e;
                i81Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                i81Var.a.l(xd6.e0(calendar.getTimeInMillis() / 1000, true), false);
                l81Var2.A0(i81Var, false);
                i81Var.c(l81Var.Q, l81Var.R);
                i81Var.b(1.0f);
                l81Var.A0(i81Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                v77 v77Var = (v77) obj;
                fu fuVar = v77Var.f;
                int i16 = v77Var.a;
                c77 c77Var = v77Var.r;
                if (c77Var != null && ub9Var.f == 0) {
                    fc2 fc2Var = (fc2) ub9Var.a;
                    fc2Var.setInvalidateSpoilersParent(c77Var.i);
                    fc2Var.B3(fuVar.getMeasuredWidth(), fuVar.getMeasuredHeight());
                    int e1 = fc2Var.getMessageObject() != null ? fc2Var.getMessageObject().e1() : 0;
                    if (i16 == 2) {
                        v77Var.d0.d.b((a77) v77Var.r.f.get(i));
                    }
                    a77 a77Var2 = (a77) v77Var.r.f.get(i);
                    c77 c77Var2 = v77Var.r;
                    fc2Var.z3(a77Var2, (v67) c77Var2.d.get(((a77) c77Var2.f.get(i)).c1()), true, true, false, false);
                    if (i16 == 1) {
                        fc2Var.setDelegate(new ak2((byte) 22));
                    }
                    if (v77Var.r.f.size() > 1) {
                        fc2Var.m3(i16 == 1, false);
                        boolean z5 = e1 == ((a77) v77Var.r.f.get(i)).e1();
                        c77 c77Var3 = v77Var.r;
                        boolean z6 = c77Var3.g.get(((a77) c77Var3.f.get(i)).e1(), false);
                        fc2Var.o3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) ub9Var.a;
                m78 m78Var = (m78) obj;
                textView2.setText((CharSequence) m78Var.f.get(i));
                textView2.setTextColor(i == m78Var.d ? m78Var.F : m78Var.E);
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                nr nrVar = new nr(context);
                Paint paint = new Paint(1);
                nrVar.a = paint;
                Paint paint2 = new Paint(1);
                nrVar.b = paint2;
                nrVar.setOrientation(1);
                nrVar.setWillNotDraw(false);
                mr mrVar = new mr(context);
                nrVar.c = mrVar;
                mrVar.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
                nrVar.addView(mrVar, rwe.r(58, 58, 1));
                TextView textView = new TextView(context);
                nrVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(xrb.w0(null, xrb.G6, false));
                nrVar.addView(textView, rwe.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, hl.M(0.5f)));
                paint2.setColor(-1);
                return new ba9(nrVar);
            case 1:
                kb0 kb0Var = (kb0) obj;
                return new ba9(new lb0(kb0Var.k3, kb0Var.getContext()));
            case 2:
                return new ba9(new i81((l81) obj, viewGroup.getContext()));
            case 3:
                return new ba9(((j62) obj).w);
            case 4:
                return new ba9(new tb((byte) 7, ((d82) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                v77 v77Var = (v77) obj;
                b87 b87Var = v77Var.d0;
                t77 t77Var = new t77(this, context2, b87Var.x, v77Var.K, b87Var.G);
                t77Var.setClipChildren(false);
                t77Var.setClipToPadding(false);
                t77Var.setDelegate(new u77(this));
                return new ba9(t77Var);
            default:
                v86 v86Var = new v86(viewGroup.getContext(), null);
                v86Var.setGravity(17);
                v86Var.setTypeface(hl.o());
                v86Var.setTextSize(1, 14.0f);
                v86Var.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
                v86Var.setEllipsize(TextUtils.TruncateAt.END);
                v86Var.setSingleLine();
                v86Var.setMaxLines(1);
                v86Var.setLayoutParams(new gb9(-2, hl.M(28.0f)));
                c3f.b(v86Var, 0.075f, 1.4f);
                return new ba9(v86Var);
        }
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                v77 v77Var = (v77) this.d;
                p77 p77Var = v77Var.e;
                b87 b87Var = v77Var.d0;
                if (v77Var.r != null && (i = v77Var.a) != 1) {
                    View view = ub9Var.a;
                    if (view instanceof fc2) {
                        fc2 fc2Var = (fc2) view;
                        if (i != 0) {
                            fc2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            v67 c = v77Var.c(fc2Var.getMessageObject());
                            fc2Var.setDrawSelectionBackground(c == null);
                            fc2Var.o3(true, c == null, false);
                            e77 e77Var = b87Var.d;
                            if (!e77Var.i && e77Var.d != null && v77Var.d(fc2Var)) {
                                a77 messageObject = fc2Var.getMessageObject();
                                e77 e77Var2 = b87Var.d;
                                ru1 ru1Var = e77Var2.d;
                                if (ru1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = e77Var2.e) < 0 || e77Var2.f <= i2)) {
                                    String str = ru1Var.i;
                                    int[] f = str == null ? null : ap9.f(messageObject, str, ru1Var.o);
                                    e77 e77Var3 = b87Var.d;
                                    if (f != null) {
                                        e77Var3.e = f[0];
                                        e77Var3.f = f[1];
                                    } else {
                                        e77Var3.e = 0;
                                        e77Var3.f = Math.min(ef7.s1(b87Var.x).l4.W1.f(), ru1.d(messageObject));
                                    }
                                }
                            }
                            e77 e77Var4 = b87Var.d;
                            if (!e77Var4.i && e77Var4.d != null && e77Var4.e >= 0 && v77Var.d(fc2Var) && !p77Var.w()) {
                                e77 e77Var5 = b87Var.d;
                                p77Var.Z(fc2Var, e77Var5.e, e77Var5.f);
                                if (v77Var.c0) {
                                    v77Var.M = D(fc2Var, b87Var.d.e, false);
                                    v77Var.N = D(fc2Var, b87Var.d.f, true);
                                    v77Var.O = true;
                                    v77Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(ub9 ub9Var, int i) {
    }

    private final void F(ub9 ub9Var, int i) {
    }
}
