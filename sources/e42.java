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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e42 extends jf9 {
    public final /* synthetic */ byte c = 0;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public int f;
    public final Object h;
    public Runnable n;
    public final /* synthetic */ Object r;

    public e42(k06 k06Var) {
        this.r = k06Var;
        v3a v3aVar = new v3a(false);
        this.h = v3aVar;
        v3aVar.a = new s15((Object) this, (byte) 19);
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                if (kg9Var.f == 0) {
                    break;
                }
                break;
            default:
                if (kg9Var.f == 1) {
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

    @Override // of9
    public final int b() {
        switch (this.c) {
            case 0:
                return this.d.size() + 2;
            default:
                int size = this.d.size();
                v3a v3aVar = (v3a) this.h;
                int size2 = v3aVar.d.size();
                int size3 = v3aVar.e.size();
                int i = size + size2;
                if (size3 != 0) {
                    i += size3 + 1;
                }
                int i2 = i + 2;
                this.f = i2;
                return i2;
        }
    }

    @Override // of9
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
                return i + (-1) != ((v3a) this.h).d.size() + this.d.size() ? 1 : 0;
        }
    }

    @Override // of9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((i42) this.r).g0();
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        CharSequence charSequence;
        long j;
        byte b = this.c;
        qzc qzcVar = null;
        r2 = null;
        r2 = null;
        r2 = null;
        CharSequence charSequence2 = null;
        Object obj = this.r;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (kg9Var.f == 0) {
                    h42 h42Var = (h42) kg9Var.a;
                    boolean z = i != b() - 2;
                    Object E = E(i);
                    if (E instanceof ex2) {
                        ex2 ex2Var = (ex2) E;
                        qzc qzcVar2 = ex2Var.m;
                        if (qzcVar2 != null) {
                            qzcVar = qzcVar2;
                        } else {
                            h42Var.setCurrentId(ex2Var.a);
                            h42Var.a(null, (CharSequence) this.e.get(i - 1), new a42(ex2Var, (byte) 1), z);
                        }
                    } else {
                        qzcVar = (qzc) E;
                    }
                    if (qzcVar != null) {
                        h42Var.a(qzcVar, (CharSequence) this.e.get(i - 1), new b42(qzcVar, b2), z);
                    }
                    boolean containsKey = ((i42) obj).Q.containsKey(y32.a(E));
                    ji2 ji2Var = h42Var.d;
                    if (ji2Var.getVisibility() != 0) {
                        ji2Var.setVisibility(0);
                    }
                    ji2Var.a(containsKey, false);
                    break;
                }
                break;
            default:
                k06 k06Var = (k06) obj;
                v3a v3aVar = (v3a) this.h;
                ArrayList arrayList = v3aVar.d;
                ArrayList arrayList2 = v3aVar.e;
                int i2 = kg9Var.f;
                View view = kg9Var.a;
                if (i2 == 0) {
                    ((oj5) view).setText(ki6.M0(2131749194, null));
                    break;
                } else if (i2 == 1) {
                    qj5 qj5Var = (qj5) view;
                    int size = this.d.size();
                    int size2 = arrayList2.size();
                    int size3 = arrayList.size();
                    int i3 = i - 1;
                    TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.d.get(i3);
                    if (tLObject != null) {
                        String K = tLObject instanceof qzc ? ((qzc) tLObject).username : pe2.K((tub) tLObject, false);
                        if (i3 < size) {
                            charSequence = (CharSequence) this.e.get(i3);
                            if (charSequence != null && !TextUtils.isEmpty(K)) {
                                break;
                            }
                            charSequence2 = charSequence;
                            charSequence = null;
                        } else if (i3 > size && !TextUtils.isEmpty(K)) {
                            String str = v3aVar.c;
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
                                    spannableStringBuilder.setSpan(new at4(aje.k6, null), C1, length + C1, 33);
                                }
                                charSequence = spannableStringBuilder;
                            } catch (Exception unused) {
                                charSequence = K;
                            }
                        }
                        Object object = qj5Var.getObject();
                        long j2 = !(object instanceof qzc) ? ((qzc) object).id : object instanceof tub ? -((tub) object).id : 0L;
                        qj5Var.d(tLObject, charSequence2, charSequence);
                        j = !(tLObject instanceof qzc) ? ((qzc) tLObject).id : tLObject instanceof tub ? -((tub) tLObject).id : 0L;
                        if (j == 0) {
                            xo6 xo6Var = k06Var.M1;
                            if (xo6Var != null && xo6Var.h(j) >= 0) {
                                qj5Var.c(true, j2 == j);
                                qj5Var.setCheckBoxEnabled(false);
                                break;
                            } else {
                                qj5Var.c(k06Var.Y1.h(j) >= 0, j2 == j);
                                qj5Var.setCheckBoxEnabled(true);
                                break;
                            }
                        }
                    }
                    charSequence = null;
                    Object object2 = qj5Var.getObject();
                    if (!(object2 instanceof qzc)) {
                    }
                    qj5Var.d(tLObject, charSequence2, charSequence);
                    if (!(tLObject instanceof qzc)) {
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

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View h42Var;
        View view;
        switch (this.c) {
            case 0:
                Context context = (Context) this.h;
                if (i == 0) {
                    h42Var = new h42(context, ((i42) this.r).c);
                } else if (i != 1) {
                    h42Var = new View(context);
                    h42Var.setTag(-33024);
                } else {
                    h42Var = new View(context);
                    h42Var.setLayoutParams(new wf9(-1, nm.M(56.0f)));
                    h42Var.setTag(-33024);
                }
                return new ue9(h42Var);
            default:
                Context context2 = viewGroup.getContext();
                if (i == 1) {
                    view = new qj5(context2, 1, 0, false);
                } else if (i == 2) {
                    view = new ub((byte) 19, context2, this);
                } else if (i != 4) {
                    oj5 oj5Var = new oj5(context2);
                    cke.h(aje.Y6, null, oj5Var);
                    Drawable drawable = oj5Var.getResources().getDrawable(R.drawable.shadowdown);
                    oj5Var.a = drawable;
                    cke.x(oj5Var, drawable, aje.Ii, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(oj5Var.getContext());
                    oj5Var.b = textView;
                    du2.t(textView, 1, 14.0f);
                    cke.X(textView, aje.Ji, null);
                    textView.setGravity((ki6.a0 ? 5 : 3) | 16);
                    oj5Var.addView(textView, nqh.d(-1, -1.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = oj5Var;
                } else {
                    view = new View(context2);
                }
                return new ue9(view);
        }
    }

    public e42(i42 i42Var, Context context) {
        this.r = i42Var;
        this.h = context;
    }
}
