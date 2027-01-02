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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o22 extends z79 {
    public final /* synthetic */ byte c = 0;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public int f;
    public final Object h;
    public Runnable n;
    public final /* synthetic */ Object r;

    public o22(xu5 xu5Var) {
        this.r = xu5Var;
        jv9 jv9Var = new jv9(false);
        this.h = jv9Var;
        jv9Var.a = new ix4((Object) this, (byte) 19);
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        switch (this.c) {
            case 0:
                if (z89Var.f == 0) {
                    break;
                }
                break;
            default:
                if (z89Var.f == 1) {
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

    @Override // d89
    public final int b() {
        switch (this.c) {
            case 0:
                return this.d.size() + 2;
            default:
                int size = this.d.size();
                jv9 jv9Var = (jv9) this.h;
                int size2 = jv9Var.d.size();
                int size3 = jv9Var.e.size();
                int i = size + size2;
                if (size3 != 0) {
                    i += size3 + 1;
                }
                int i2 = i + 2;
                this.f = i2;
                return i2;
        }
    }

    @Override // d89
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
                return i + (-1) != ((jv9) this.h).d.size() + this.d.size() ? 1 : 0;
        }
    }

    @Override // d89
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((s22) this.r).g0();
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
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        CharSequence charSequence;
        long j;
        byte b = this.c;
        w8d w8dVar = null;
        r2 = null;
        r2 = null;
        r2 = null;
        CharSequence charSequence2 = null;
        Object obj = this.r;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (z89Var.f == 0) {
                    r22 r22Var = (r22) z89Var.a;
                    boolean z = i != b() - 2;
                    Object E = E(i);
                    if (E instanceof tu2) {
                        tu2 tu2Var = (tu2) E;
                        w8d w8dVar2 = tu2Var.m;
                        if (w8dVar2 != null) {
                            w8dVar = w8dVar2;
                        } else {
                            r22Var.setCurrentId(tu2Var.a);
                            r22Var.a(null, (CharSequence) this.e.get(i - 1), new k22(tu2Var, (byte) 1), z);
                        }
                    } else {
                        w8dVar = (w8d) E;
                    }
                    if (w8dVar != null) {
                        r22Var.a(w8dVar, (CharSequence) this.e.get(i - 1), new l22(w8dVar, b2), z);
                    }
                    boolean containsKey = ((s22) obj).Q.containsKey(i22.a(E));
                    cg2 cg2Var = r22Var.d;
                    if (cg2Var.getVisibility() != 0) {
                        cg2Var.setVisibility(0);
                    }
                    cg2Var.a(containsKey, false);
                    break;
                }
                break;
            default:
                xu5 xu5Var = (xu5) obj;
                jv9 jv9Var = (jv9) this.h;
                ArrayList arrayList = jv9Var.d;
                ArrayList arrayList2 = jv9Var.e;
                int i2 = z89Var.f;
                View view = z89Var.a;
                if (i2 == 0) {
                    ((ve5) view).setText(md6.M0(2131749194, null));
                    break;
                } else if (i2 == 1) {
                    xe5 xe5Var = (xe5) view;
                    int size = this.d.size();
                    int size2 = arrayList2.size();
                    int size3 = arrayList.size();
                    int i3 = i - 1;
                    TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.d.get(i3);
                    if (tLObject != null) {
                        String K = tLObject instanceof w8d ? ((w8d) tLObject).username : lc2.K(false, (jlb) tLObject);
                        if (i3 < size) {
                            charSequence = (CharSequence) this.e.get(i3);
                            if (charSequence != null && !TextUtils.isEmpty(K)) {
                                break;
                            }
                            charSequence2 = charSequence;
                            charSequence = null;
                        } else if (i3 > size && !TextUtils.isEmpty(K)) {
                            String str = jv9Var.c;
                            if (str.startsWith("@")) {
                                str = str.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                spannableStringBuilder.append((CharSequence) "@");
                                spannableStringBuilder.append((CharSequence) K);
                                int C1 = pm.C1(K, str);
                                if (C1 != -1) {
                                    int length = str.length();
                                    if (C1 == 0) {
                                        length++;
                                    } else {
                                        C1++;
                                    }
                                    spannableStringBuilder.setSpan(new to4(eve.k6, null), C1, length + C1, 33);
                                }
                                charSequence = spannableStringBuilder;
                            } catch (Exception unused) {
                                charSequence = K;
                            }
                        }
                        Object object = xe5Var.getObject();
                        long j2 = !(object instanceof w8d) ? ((w8d) object).id : object instanceof jlb ? -((jlb) object).id : 0L;
                        xe5Var.d(tLObject, charSequence2, charSequence);
                        j = !(tLObject instanceof w8d) ? ((w8d) tLObject).id : tLObject instanceof jlb ? -((jlb) tLObject).id : 0L;
                        if (j == 0) {
                            xj6 xj6Var = xu5Var.M1;
                            if (xj6Var != null && xj6Var.h(j) >= 0) {
                                xe5Var.c(true, j2 == j);
                                xe5Var.setCheckBoxEnabled(false);
                                break;
                            } else {
                                xe5Var.c(xu5Var.Y1.h(j) >= 0, j2 == j);
                                xe5Var.setCheckBoxEnabled(true);
                                break;
                            }
                        }
                    }
                    charSequence = null;
                    Object object2 = xe5Var.getObject();
                    if (!(object2 instanceof w8d)) {
                    }
                    xe5Var.d(tLObject, charSequence2, charSequence);
                    if (!(tLObject instanceof w8d)) {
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

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View r22Var;
        View view;
        switch (this.c) {
            case 0:
                Context context = (Context) this.h;
                if (i == 0) {
                    r22Var = new r22(context, ((s22) this.r).c);
                } else if (i != 1) {
                    r22Var = new View(context);
                    r22Var.setTag(-33024);
                } else {
                    r22Var = new View(context);
                    r22Var.setLayoutParams(new l89(-1, pm.M(56.0f)));
                    r22Var.setTag(-33024);
                }
                return new k79(r22Var);
            default:
                Context context2 = viewGroup.getContext();
                if (i == 1) {
                    view = new xe5(context2, 1, 0, false);
                } else if (i == 2) {
                    view = new wb((byte) 20, context2, this);
                } else if (i != 4) {
                    ve5 ve5Var = new ve5(context2);
                    fwe.h(eve.Y6, null, ve5Var);
                    Drawable drawable = ve5Var.getResources().getDrawable(R.drawable.shadowdown);
                    ve5Var.a = drawable;
                    fwe.x(ve5Var, drawable, eve.Ii, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(ve5Var.getContext());
                    ve5Var.b = textView;
                    sr2.s(textView, 1, 14.0f);
                    fwe.X(textView, eve.Ji, null);
                    textView.setGravity((md6.a0 ? 5 : 3) | 16);
                    ve5Var.addView(textView, f2i.d(-1, -1.0f, (md6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = ve5Var;
                } else {
                    view = new View(context2);
                }
                return new k79(view);
        }
    }

    public o22(s22 s22Var, Context context) {
        this.r = s22Var;
        this.h = context;
    }
}
