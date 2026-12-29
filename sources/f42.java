// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f42 extends bh9 {
    public final /* synthetic */ byte c = 0;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public int f;
    public final Object h;
    public Runnable n;
    public final /* synthetic */ Object r;

    public f42(l06 l06Var) {
        this.r = l06Var;
        q5a q5aVar = new q5a(false);
        this.h = q5aVar;
        q5aVar.a = new t15((Object) this, (byte) 19);
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                if (ci9Var.f == 0) {
                    break;
                }
                break;
            default:
                if (ci9Var.f == 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // gh9
    public final int b() {
        switch (this.c) {
            case 0:
                return this.d.size() + 2;
            default:
                int size = this.d.size();
                q5a q5aVar = (q5a) this.h;
                int size2 = q5aVar.d.size();
                int size3 = q5aVar.e.size();
                int i = size + size2;
                if (size3 != 0) {
                    i += size3 + 1;
                }
                int i2 = i + 2;
                this.f = i2;
                return i2;
        }
    }

    @Override // gh9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 1;
                }
                return i == b() - 1 ? 2 : 0;
            default:
                if (i == 0) {
                    return 2;
                }
                if (i == this.f - 1) {
                    return 4;
                }
                return i + (-1) != ((q5a) this.h).d.size() + this.d.size() ? 1 : 0;
        }
    }

    @Override // gh9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((j42) this.r).g0();
                break;
            default:
                super.f();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a1, code lost:
    
        if (r13.toString().startsWith("@" + r7) == false) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f8  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        CharSequence charSequence;
        long j;
        byte b = this.c;
        k2d k2dVar = null;
        r2 = null;
        r2 = null;
        r2 = null;
        CharSequence charSequence2 = null;
        Object obj = this.r;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (ci9Var.f == 0) {
                    i42 i42Var = (i42) ci9Var.a;
                    boolean z = i != b() - 2;
                    Object E = E(i);
                    if (E instanceof gx2) {
                        gx2 gx2Var = (gx2) E;
                        k2d k2dVar2 = gx2Var.m;
                        if (k2dVar2 != null) {
                            k2dVar = k2dVar2;
                        } else {
                            i42Var.setCurrentId(gx2Var.a);
                            i42Var.a(null, (CharSequence) this.e.get(i - 1), new b42(gx2Var, (byte) 1), z);
                        }
                    } else {
                        k2dVar = (k2d) E;
                    }
                    if (k2dVar != null) {
                        i42Var.a(k2dVar, (CharSequence) this.e.get(i - 1), new c42(k2dVar, b2), z);
                    }
                    boolean containsKey = ((j42) obj).Q.containsKey(z32.a(E));
                    ki2 ki2Var = i42Var.d;
                    if (ki2Var.getVisibility() != 0) {
                        ki2Var.setVisibility(0);
                    }
                    ki2Var.a(containsKey, false);
                    break;
                }
                break;
            default:
                l06 l06Var = (l06) obj;
                q5a q5aVar = (q5a) this.h;
                ArrayList arrayList = q5aVar.d;
                ArrayList arrayList2 = q5aVar.e;
                int i2 = ci9Var.f;
                View view = ci9Var.a;
                if (i2 == 0) {
                    ((qj5) view).setText(fj6.M0(2131749194, null));
                    break;
                } else if (i2 == 1) {
                    sj5 sj5Var = (sj5) view;
                    int size = this.d.size();
                    int size2 = arrayList2.size();
                    int size3 = arrayList.size();
                    int i3 = i - 1;
                    TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.d.get(i3);
                    if (tLObject != null) {
                        String K = tLObject instanceof k2d ? ((k2d) tLObject).username : qe2.K((bxb) tLObject, false);
                        if (i3 < size) {
                            charSequence = (CharSequence) this.e.get(i3);
                            if (charSequence != null && !TextUtils.isEmpty(K)) {
                                break;
                            }
                            charSequence2 = charSequence;
                            charSequence = null;
                        } else if (i3 > size && !TextUtils.isEmpty(K)) {
                            String str = q5aVar.c;
                            if (str.startsWith("@")) {
                                str = str.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                spannableStringBuilder.append((CharSequence) "@");
                                spannableStringBuilder.append((CharSequence) K);
                                int C1 = nm.C1(K, str);
                                if (C1 != -1) {
                                    int length = str.length();
                                    if (C1 == 0) {
                                        length++;
                                    } else {
                                        C1++;
                                    }
                                    spannableStringBuilder.setSpan(new bt4(yle.k6, null), C1, length + C1, 33);
                                }
                                charSequence = spannableStringBuilder;
                            } catch (Exception unused) {
                                charSequence = K;
                            }
                        }
                        Object object = sj5Var.getObject();
                        long j2 = !(object instanceof k2d) ? ((k2d) object).id : object instanceof bxb ? -((bxb) object).id : 0L;
                        sj5Var.d(tLObject, charSequence2, charSequence);
                        j = !(tLObject instanceof k2d) ? ((k2d) tLObject).id : tLObject instanceof bxb ? -((bxb) tLObject).id : 0L;
                        if (j == 0) {
                            sp6 sp6Var = l06Var.M1;
                            if (sp6Var != null && sp6Var.h(j) >= 0) {
                                sj5Var.c(true, j2 == j);
                                sj5Var.setCheckBoxEnabled(false);
                                break;
                            } else {
                                sj5Var.c(l06Var.Y1.h(j) >= 0, j2 == j);
                                sj5Var.setCheckBoxEnabled(true);
                                break;
                            }
                        }
                    }
                    charSequence = null;
                    Object object2 = sj5Var.getObject();
                    if (!(object2 instanceof k2d)) {
                    }
                    sj5Var.d(tLObject, charSequence2, charSequence);
                    if (!(tLObject instanceof k2d)) {
                    }
                    if (j == 0) {
                    }
                } else if (i2 == 2) {
                    view.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View i42Var;
        View view;
        switch (this.c) {
            case 0:
                Context context = (Context) this.h;
                if (i == 0) {
                    i42Var = new i42(context, ((j42) this.r).c);
                } else if (i != 1) {
                    i42Var = new View(context);
                    i42Var.setTag(-33024);
                } else {
                    i42Var = new View(context);
                    i42Var.setLayoutParams(new oh9(-1, nm.M(56.0f)));
                    i42Var.setTag(-33024);
                }
                return new mg9(i42Var);
            default:
                Context context2 = viewGroup.getContext();
                if (i == 1) {
                    view = new sj5(context2, 1, 0, false);
                } else if (i == 2) {
                    view = new ub((byte) 19, context2, this);
                } else if (i != 4) {
                    qj5 qj5Var = new qj5(context2);
                    ane.h(yle.Y6, null, qj5Var);
                    Drawable drawable = qj5Var.getResources().getDrawable(R.drawable.shadowdown);
                    qj5Var.a = drawable;
                    ane.x(qj5Var, drawable, yle.Ii, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(qj5Var.getContext());
                    qj5Var.b = textView;
                    eu2.t(textView, 1, 14.0f);
                    ane.X(textView, yle.Ji, null);
                    textView.setGravity((fj6.a0 ? 5 : 3) | 16);
                    qj5Var.addView(textView, euh.d(-1, -1.0f, (fj6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = qj5Var;
                } else {
                    view = new View(context2);
                }
                return new mg9(view);
        }
    }

    public f42(j42 j42Var, Context context) {
        this.r = j42Var;
        this.h = context;
    }
}
