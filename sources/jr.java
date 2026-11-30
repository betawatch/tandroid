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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jr extends r99 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jr(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(ec2 ec2Var, int i, boolean z) {
        int w;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        w57 w57Var;
        if (ec2Var != null) {
            lc2 lc2Var = ec2Var.vb;
            y57 messageObject = ec2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    ec2Var.V2(true);
                    pn9 pn9Var = messageObject.y2;
                    ArrayList arrayList2 = pn9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) pn9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((apb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((apb) arrayList2.get(size)).getY() + ec2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.c1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (w57Var = ec2Var.m3) == null) {
                        ec2Var.V2(true);
                        int i2 = ec2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        w = ec2Var.v1 ? ck9.w(10.0f, ec2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        w = (int) ec2Var.t3;
                        charSequence = messageObject.z;
                        arrayList = w57Var.e;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            v57 v57Var = (v57) arrayList.get(i3);
                            StaticLayout staticLayout = v57Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = v57Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = w + ((int) (v57Var.p(arrayList, lc2Var) + v57Var.f + v57Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - v57Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + v57Var.p(arrayList, lc2Var) + w + v57Var.f;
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

    @Override // r99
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
                a67 a67Var = ((t67) obj).r;
                if (a67Var == null) {
                    return 0;
                }
                return a67Var.f.size();
            default:
                return ((f68) obj).f.size();
        }
    }

    @Override // r99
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

    @Override // r99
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
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], jrb, kqb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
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
                nr nrVar = (nr) na9Var.a;
                i36 i36Var = (i36) ((or) obj).f3.get(i);
                int i5 = nr.h;
                mr mrVar = nrVar.c;
                int i6 = i36Var.b;
                int i7 = i36Var.d;
                mrVar.setImageResource(i6);
                TextView textView = nrVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!i36Var.e || pdc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(sc6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(sc6.M0(i7, null)));
                    fn2 fn2Var = new fn2(R.drawable.msg_mini_premiumlock, 0);
                    fn2Var.n = 1;
                    fn2Var.c(gl.M(13.0f));
                    spannableString.setSpan(fn2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = gl.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                nrVar.b(bue.a(i36Var), false);
                int M = gl.M(18.0f);
                int i8 = pqb.i6;
                nrb.R(mrVar, pqb.i0(M, M, M, M, 0, pqb.w0(r12, i8, false), -16777216), r12, nrb.M(i8), r12);
                mrVar.setForeground(i36Var.c);
                break;
            case 1:
                kb0 kb0Var = (kb0) obj;
                ob0 ob0Var = kb0Var.k3;
                ArrayList arrayList = kb0Var.f3;
                lb0 lb0Var = (lb0) na9Var.a;
                if (na9Var.f != 0) {
                    lb0Var.d = true;
                    i2 = ((e) ob0Var).currentAccount;
                    boolean z3 = !pdc.h(i2).p();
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
                        if (!pdc.h(i3).p()) {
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
                i81 i81Var = (i81) na9Var.a;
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
                            y57 y57Var = ((j81) sparseArray2.get(keyAt)).a;
                            if (y57Var != null) {
                                boolean t2 = y57Var.t2();
                                if (y57.K4(y57Var.k)) {
                                    TLRPC.Document F0 = y57Var.F0();
                                    TLRPC.PhotoSize x = tc4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = tc4.x(F0.thumbs, ep7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (y57Var.I1 != null) {
                                            imageReceiver.d0(io5.c(x2, F0), t2 ? "5_5_b" : "44_44", y57Var.I1, null, y57Var, 0);
                                        } else {
                                            imageReceiver.b0(io5.c(x2, F0), t2 ? "5_5_b" : "44_44", io5.c(x, F0), "b", null, y57Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = y57Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !y57Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = tc4.x(y57Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = tc4.x(y57Var.p0, ep7.q5, false, x3, false);
                                        if (!y57Var.z0) {
                                            i4 = ((e) l81Var2).currentAccount;
                                            if (!vq3.q(i4).d(y57Var)) {
                                                BitmapDrawable bitmapDrawable2 = y57Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, y57Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, io5.f(x3, y57Var.n0), "b", null, y57Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = y57Var.I1;
                                        TLObject tLObject = y57Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            io5 f = io5.f(x4, tLObject);
                                            String str = t2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = y57Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, y57Var, y57.Q5(y57Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(io5.f(x4, tLObject), t2 ? "5_5_b" : "44_44", io5.f(x3, y57Var.n0), "b", null, x4 != null ? x4.size : 0L, null, y57Var, y57.Q5(y57Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.q0(gl.M(22.0f));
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
                i81Var.a.l(sc6.e0(calendar.getTimeInMillis() / 1000, true), false);
                l81Var2.A0(i81Var, false);
                i81Var.c(l81Var.Q, l81Var.R);
                i81Var.b(1.0f);
                l81Var.A0(i81Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                t67 t67Var = (t67) obj;
                fu fuVar = t67Var.f;
                int i16 = t67Var.a;
                a67 a67Var = t67Var.r;
                if (a67Var != null && na9Var.f == 0) {
                    ec2 ec2Var = (ec2) na9Var.a;
                    ec2Var.setInvalidateSpoilersParent(a67Var.i);
                    ec2Var.B3(fuVar.getMeasuredWidth(), fuVar.getMeasuredHeight());
                    int e1 = ec2Var.getMessageObject() != null ? ec2Var.getMessageObject().e1() : 0;
                    if (i16 == 2) {
                        t67Var.d0.d.b((y57) t67Var.r.f.get(i));
                    }
                    y57 y57Var2 = (y57) t67Var.r.f.get(i);
                    a67 a67Var2 = t67Var.r;
                    ec2Var.z3(y57Var2, (t57) a67Var2.d.get(((y57) a67Var2.f.get(i)).c1()), true, true, false, false);
                    if (i16 == 1) {
                        ec2Var.setDelegate(new zj2((byte) 22));
                    }
                    if (t67Var.r.f.size() > 1) {
                        ec2Var.m3(i16 == 1, false);
                        boolean z5 = e1 == ((y57) t67Var.r.f.get(i)).e1();
                        a67 a67Var3 = t67Var.r;
                        boolean z6 = a67Var3.g.get(((y57) a67Var3.f.get(i)).e1(), false);
                        ec2Var.o3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) na9Var.a;
                f68 f68Var = (f68) obj;
                textView2.setText((CharSequence) f68Var.f.get(i));
                textView2.setTextColor(i == f68Var.d ? f68Var.F : f68Var.E);
                break;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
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
                mrVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                nrVar.addView(mrVar, que.r(58, 58, 1));
                TextView textView = new TextView(context);
                nrVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(pqb.w0(null, pqb.G6, false));
                nrVar.addView(textView, que.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, gl.M(0.5f)));
                paint2.setColor(-1);
                return new v89(nrVar);
            case 1:
                kb0 kb0Var = (kb0) obj;
                return new v89(new lb0(kb0Var.k3, kb0Var.getContext()));
            case 2:
                return new v89(new i81((l81) obj, viewGroup.getContext()));
            case 3:
                return new v89(((i62) obj).w);
            case 4:
                return new v89(new sb((byte) 7, ((c82) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                t67 t67Var = (t67) obj;
                z67 z67Var = t67Var.d0;
                r67 r67Var = new r67(this, context2, z67Var.x, t67Var.K, z67Var.G);
                r67Var.setClipChildren(false);
                r67Var.setClipToPadding(false);
                r67Var.setDelegate(new s67(this));
                return new v89(r67Var);
            default:
                s76 s76Var = new s76(viewGroup.getContext(), null);
                s76Var.setGravity(17);
                s76Var.setTypeface(gl.o());
                s76Var.setTextSize(1, 14.0f);
                s76Var.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
                s76Var.setEllipsize(TextUtils.TruncateAt.END);
                s76Var.setSingleLine();
                s76Var.setMaxLines(1);
                s76Var.setLayoutParams(new z99(-2, gl.M(28.0f)));
                g1f.b(s76Var, 0.075f, 1.4f);
                return new v89(s76Var);
        }
    }

    @Override // r99
    public final void y(na9 na9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                t67 t67Var = (t67) this.d;
                n67 n67Var = t67Var.e;
                z67 z67Var = t67Var.d0;
                if (t67Var.r != null && (i = t67Var.a) != 1) {
                    View view = na9Var.a;
                    if (view instanceof ec2) {
                        ec2 ec2Var = (ec2) view;
                        if (i != 0) {
                            ec2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            t57 c = t67Var.c(ec2Var.getMessageObject());
                            ec2Var.setDrawSelectionBackground(c == null);
                            ec2Var.o3(true, c == null, false);
                            c67 c67Var = z67Var.d;
                            if (!c67Var.i && c67Var.d != null && t67Var.d(ec2Var)) {
                                y57 messageObject = ec2Var.getMessageObject();
                                c67 c67Var2 = z67Var.d;
                                ru1 ru1Var = c67Var2.d;
                                if (ru1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = c67Var2.e) < 0 || c67Var2.f <= i2)) {
                                    String str = ru1Var.i;
                                    int[] f = str == null ? null : tn9.f(messageObject, str, ru1Var.o);
                                    c67 c67Var3 = z67Var.d;
                                    if (f != null) {
                                        c67Var3.e = f[0];
                                        c67Var3.f = f[1];
                                    } else {
                                        c67Var3.e = 0;
                                        c67Var3.f = Math.min(ce7.s1(z67Var.x).l4.V1.f(), ru1.d(messageObject));
                                    }
                                }
                            }
                            c67 c67Var4 = z67Var.d;
                            if (!c67Var4.i && c67Var4.d != null && c67Var4.e >= 0 && t67Var.d(ec2Var) && !n67Var.w()) {
                                c67 c67Var5 = z67Var.d;
                                n67Var.Z(ec2Var, c67Var5.e, c67Var5.f);
                                if (t67Var.c0) {
                                    t67Var.M = D(ec2Var, z67Var.d.e, false);
                                    t67Var.N = D(ec2Var, z67Var.d.f, true);
                                    t67Var.O = true;
                                    t67Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(na9 na9Var, int i) {
    }

    private final void F(na9 na9Var, int i) {
    }
}
