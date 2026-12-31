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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b32 extends qb9 {
    public final /* synthetic */ byte c = 0;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public int f;
    public final Object h;
    public Runnable n;
    public final /* synthetic */ Object r;

    public b32(zw5 zw5Var) {
        this.r = zw5Var;
        sz9 sz9Var = new sz9(false);
        this.h = sz9Var;
        sz9Var.a = new dz4((Object) this, (byte) 19);
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                if (rc9Var.f == 0) {
                    break;
                }
                break;
            default:
                if (rc9Var.f == 1) {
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

    @Override // vb9
    public final int b() {
        switch (this.c) {
            case 0:
                return this.d.size() + 2;
            default:
                int size = this.d.size();
                sz9 sz9Var = (sz9) this.h;
                int size2 = sz9Var.d.size();
                int size3 = sz9Var.e.size();
                int i = size + size2;
                if (size3 != 0) {
                    i += size3 + 1;
                }
                int i2 = i + 2;
                this.f = i2;
                return i2;
        }
    }

    @Override // vb9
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
                return i + (-1) != ((sz9) this.h).d.size() + this.d.size() ? 1 : 0;
        }
    }

    @Override // vb9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((f32) this.r).f0();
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
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        CharSequence charSequence;
        long j;
        byte b = this.c;
        s8d s8dVar = null;
        r2 = null;
        r2 = null;
        r2 = null;
        CharSequence charSequence2 = null;
        Object obj = this.r;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (rc9Var.f == 0) {
                    e32 e32Var = (e32) rc9Var.a;
                    boolean z = i != b() - 2;
                    Object E = E(i);
                    if (E instanceof rv2) {
                        rv2 rv2Var = (rv2) E;
                        s8d s8dVar2 = rv2Var.m;
                        if (s8dVar2 != null) {
                            s8dVar = s8dVar2;
                        } else {
                            e32Var.setCurrentId(rv2Var.a);
                            e32Var.a(null, (CharSequence) this.e.get(i - 1), new x22(rv2Var, (byte) 1), z);
                        }
                    } else {
                        s8dVar = (s8d) E;
                    }
                    if (s8dVar != null) {
                        e32Var.a(s8dVar, (CharSequence) this.e.get(i - 1), new y22(s8dVar, b2), z);
                    }
                    boolean containsKey = ((f32) obj).Q.containsKey(v22.a(E));
                    xg2 xg2Var = e32Var.d;
                    if (xg2Var.getVisibility() != 0) {
                        xg2Var.setVisibility(0);
                    }
                    xg2Var.a(containsKey, false);
                    break;
                }
                break;
            default:
                zw5 zw5Var = (zw5) obj;
                sz9 sz9Var = (sz9) this.h;
                ArrayList arrayList = sz9Var.d;
                ArrayList arrayList2 = sz9Var.e;
                int i2 = rc9Var.f;
                View view = rc9Var.a;
                if (i2 == 0) {
                    ((rg5) view).setText(rf6.M0(2131749194, null));
                    break;
                } else if (i2 == 1) {
                    tg5 tg5Var = (tg5) view;
                    int size = this.d.size();
                    int size2 = arrayList2.size();
                    int size3 = arrayList.size();
                    int i3 = i - 1;
                    TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.d.get(i3);
                    if (tLObject != null) {
                        String K = tLObject instanceof s8d ? ((s8d) tLObject).username : gd2.K(false, (iqb) tLObject);
                        if (i3 < size) {
                            charSequence = (CharSequence) this.e.get(i3);
                            if (charSequence != null && !TextUtils.isEmpty(K)) {
                                break;
                            }
                            charSequence2 = charSequence;
                            charSequence = null;
                        } else if (i3 > size && !TextUtils.isEmpty(K)) {
                            String str = sz9Var.c;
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
                                    spannableStringBuilder.setSpan(new nq4(ave.k6, null), C1, length + C1, 33);
                                }
                                charSequence = spannableStringBuilder;
                            } catch (Exception unused) {
                                charSequence = K;
                            }
                        }
                        Object object = tg5Var.getObject();
                        long j2 = !(object instanceof s8d) ? ((s8d) object).id : object instanceof iqb ? -((iqb) object).id : 0L;
                        tg5Var.d(tLObject, charSequence2, charSequence);
                        j = !(tLObject instanceof s8d) ? ((s8d) tLObject).id : tLObject instanceof iqb ? -((iqb) tLObject).id : 0L;
                        if (j == 0) {
                            bm6 bm6Var = zw5Var.M1;
                            if (bm6Var != null && bm6Var.h(j) >= 0) {
                                tg5Var.c(true, j2 == j);
                                tg5Var.setCheckBoxEnabled(false);
                                break;
                            } else {
                                tg5Var.c(zw5Var.Y1.h(j) >= 0, j2 == j);
                                tg5Var.setCheckBoxEnabled(true);
                                break;
                            }
                        }
                    }
                    charSequence = null;
                    Object object2 = tg5Var.getObject();
                    if (!(object2 instanceof s8d)) {
                    }
                    tg5Var.d(tLObject, charSequence2, charSequence);
                    if (!(tLObject instanceof s8d)) {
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

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View e32Var;
        View view;
        switch (this.c) {
            case 0:
                Context context = (Context) this.h;
                if (i == 0) {
                    e32Var = new e32(context, ((f32) this.r).c);
                } else if (i != 1) {
                    e32Var = new View(context);
                    e32Var.setTag(-33024);
                } else {
                    e32Var = new View(context);
                    e32Var.setLayoutParams(new dc9(-1, pm.M(56.0f)));
                    e32Var.setTag(-33024);
                }
                return new bb9(e32Var);
            default:
                Context context2 = viewGroup.getContext();
                if (i == 1) {
                    view = new tg5(context2, 1, 0, false);
                } else if (i == 2) {
                    view = new wb((byte) 20, context2, this);
                } else if (i != 4) {
                    rg5 rg5Var = new rg5(context2);
                    bwe.h(ave.Y6, null, rg5Var);
                    Drawable drawable = rg5Var.getResources().getDrawable(R.drawable.shadowdown);
                    rg5Var.a = drawable;
                    bwe.x(rg5Var, drawable, ave.Ii, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(rg5Var.getContext());
                    rg5Var.b = textView;
                    os2.t(textView, 1, 14.0f);
                    bwe.X(textView, ave.Ji, null);
                    textView.setGravity((rf6.a0 ? 5 : 3) | 16);
                    rg5Var.addView(textView, g2i.d(-1, -1.0f, (rf6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = rg5Var;
                } else {
                    view = new View(context2);
                }
                return new bb9(view);
        }
    }

    public b32(f32 f32Var, Context context) {
        this.r = f32Var;
        this.h = context;
    }
}
