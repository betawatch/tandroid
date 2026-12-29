// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class j5a extends bh9 {
    public boolean H;
    public int I;
    public int J;
    public ArrayList K;
    public ArrayList L;
    public String M;
    public int N;
    public Context c;
    public ArrayList d;
    public ArrayList e;
    public q5a f;
    public sp6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        q5a q5aVar = this.f;
        int size3 = q5aVar.e.size();
        ArrayList arrayList = q5aVar.j;
        int size4 = arrayList.size();
        if (i >= 0 && i < size) {
            return this.d.get(i);
        }
        int i2 = i - size;
        if (size2 > 0) {
            if (i2 == 0) {
                return null;
            }
            if (i2 > 0 && i2 <= size2) {
                return this.L.get(i2 - 1);
            }
            i2 -= size2 + 1;
        }
        if (i2 >= 0 && i2 < size4) {
            return arrayList.get(i2);
        }
        int i3 = i2 - size4;
        if (i3 <= 0 || i3 > size3) {
            return null;
        }
        return q5aVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        this.d.clear();
        this.L.clear();
        this.e.clear();
        if (this.r) {
            this.f.g(null, true, false, this.s, this.w, this.y, this.x, 0, 0);
        }
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Timer timer2 = new Timer();
        this.n = timer2;
        timer2.schedule(new f03(this, str, (byte) 3), 200L, 300L);
    }

    @Override // gh9
    public final int b() {
        q5a q5aVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = q5aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = q5aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // gh9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof gx2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int C1;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                kd5 kd5Var = (kd5) view;
                if (i == this.N) {
                    kd5Var.setText(fj6.M0(2131748749, null));
                    return;
                } else if (E(i) == null) {
                    kd5Var.setText(fj6.M0(2131749194, null));
                    return;
                } else {
                    kd5Var.setText(fj6.M0(2131746815, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    gx2 gx2Var = (gx2) E(i);
                    ((l59) view).w(gx2Var, null, jx2.m(0, gx2Var.i, gx2Var.j), mob.l(new StringBuilder("+"), (String) gx2Var.g.get(0), kh8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            pie pieVar = (pie) view;
            pieVar.g(-1, yle.i6);
            pieVar.k(fj6.a0(null, null, 2131754445, kh8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof k2d) {
                k2d k2dVar = (k2d) tLObject;
                str = faf.p(k2dVar);
                if (str != null && this.M != null && !str.toLowerCase().contains(this.M.toLowerCase()) && k2dVar.usernames != null) {
                    for (int i3 = 0; i3 < k2dVar.usernames.size(); i3++) {
                        a4d a4dVar = k2dVar.usernames.get(i3);
                        if (a4dVar != null && a4dVar.active && a4dVar.username.toLowerCase().contains(this.M.toLowerCase())) {
                            str = a4dVar.username;
                        }
                    }
                }
                j = k2dVar.id;
                z = k2dVar.self;
            } else if (tLObject instanceof bxb) {
                bxb bxbVar = (bxb) tLObject;
                str = qe2.K(bxbVar, false);
                j = bxbVar.id;
                z = false;
            } else {
                j = 0;
                z = false;
                str = null;
            }
            if (i >= this.d.size()) {
                if (i <= this.d.size() || str == null) {
                    charSequence = null;
                    charSequence2 = null;
                } else {
                    String str3 = this.f.c;
                    if (str3 != null && str3.startsWith("@")) {
                        str3 = str3.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append("@");
                        spannableStringBuilder.append((CharSequence) str);
                        if (str3 != null && (C1 = nm.C1(str, str3)) != -1) {
                            int length = str3.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder.setSpan(new bt4(yle.k6, null), C1, length + C1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                l59 l59Var = (l59) view;
                if (z) {
                }
                l59Var.w(tLObject, null, charSequence, charSequence2, false, z);
                l59Var.v(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                l59 l59Var2 = (l59) view;
                if (z) {
                    charSequence = fj6.M0(2131745430, null);
                }
                l59Var2.w(tLObject, null, charSequence, charSequence2, false, z);
                l59Var2.v(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            l59 l59Var22 = (l59) view;
            if (z) {
            }
            l59Var22.w(tLObject, null, charSequence, charSequence2, false, z);
            l59Var22.v(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        l59 l59Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            l59 l59Var2 = new l59(context, null);
            l59Var2.Q0 = true;
            l59Var2.I0 = true;
            l59Var = l59Var2;
        } else if (i == 1) {
            kd5 kd5Var = new kd5(26, null, context);
            kd5Var.setNoBackground(true);
            l59Var = kd5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new h82(context, (byte) 24);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new pie(16, context, false);
                } else {
                    lp4 lp4Var = new lp4(context, null);
                    lp4Var.setIsSingleCell(true);
                    lp4Var.setViewType(29);
                    ane.h(yle.X5, null, lp4Var);
                    l59Var = lp4Var;
                }
                return new mg9(view);
            }
            l59 l59Var3 = new l59(context, null);
            l59Var3.Q0 = true;
            l59Var3.I0 = true;
            l59Var = l59Var3;
        }
        view = l59Var;
        return new mg9(view);
    }
}
