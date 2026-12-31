// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class lz9 extends qb9 {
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
    public sz9 f;
    public bm6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        sz9 sz9Var = this.f;
        int size3 = sz9Var.e.size();
        ArrayList arrayList = sz9Var.j;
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
        return sz9Var.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            qe4.g(e, true);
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
        timer2.schedule(new qy2(this, str, (byte) 3), 200L, 300L);
    }

    @Override // vb9
    public final int b() {
        sz9 sz9Var = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = sz9Var.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = sz9Var.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // vb9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof rv2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int C1;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                qa5 qa5Var = (qa5) view;
                if (i == this.N) {
                    qa5Var.setText(rf6.M0(2131748749, null));
                    return;
                } else if (E(i) == null) {
                    qa5Var.setText(rf6.M0(2131749194, null));
                    return;
                } else {
                    qa5Var.setText(rf6.M0(2131746815, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    rv2 rv2Var = (rv2) E(i);
                    ((f09) view).v(rv2Var, null, uv2.m(0, rv2Var.i, rv2Var.j), loa.m(new StringBuilder("+"), (String) rv2Var.g.get(0), oc8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            rre rreVar = (rre) view;
            rreVar.g(-1, ave.i6);
            rreVar.k(rf6.a0(null, null, 2131754445, oc8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof s8d) {
                s8d s8dVar = (s8d) tLObject;
                str = iif.p(s8dVar);
                if (str != null && this.M != null && !str.toLowerCase().contains(this.M.toLowerCase()) && s8dVar.usernames != null) {
                    for (int i3 = 0; i3 < s8dVar.usernames.size(); i3++) {
                        sad sadVar = s8dVar.usernames.get(i3);
                        if (sadVar != null && sadVar.active && sadVar.username.toLowerCase().contains(this.M.toLowerCase())) {
                            str = sadVar.username;
                        }
                    }
                }
                j = s8dVar.id;
                z = s8dVar.self;
            } else if (tLObject instanceof iqb) {
                iqb iqbVar = (iqb) tLObject;
                str = gd2.K(false, iqbVar);
                j = iqbVar.id;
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
                        if (str3 != null && (C1 = pm.C1(str, str3)) != -1) {
                            int length = str3.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder.setSpan(new nq4(ave.k6, null), C1, length + C1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                f09 f09Var = (f09) view;
                if (z) {
                }
                f09Var.v(tLObject, null, charSequence, charSequence2, false, z);
                f09Var.u(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                f09 f09Var2 = (f09) view;
                if (z) {
                    charSequence = rf6.M0(2131745430, null);
                }
                f09Var2.v(tLObject, null, charSequence, charSequence2, false, z);
                f09Var2.u(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            f09 f09Var22 = (f09) view;
            if (z) {
            }
            f09Var22.v(tLObject, null, charSequence, charSequence2, false, z);
            f09Var22.u(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        f09 f09Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            f09 f09Var2 = new f09(context, null);
            f09Var2.Q0 = true;
            f09Var2.I0 = true;
            f09Var = f09Var2;
        } else if (i == 1) {
            qa5 qa5Var = new qa5(26, null, context);
            qa5Var.setNoBackground(true);
            f09Var = qa5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new b72(context, (byte) 24);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new rre(16, context, false);
                } else {
                    zm4 zm4Var = new zm4(context, null);
                    zm4Var.setIsSingleCell(true);
                    zm4Var.setViewType(29);
                    bwe.h(ave.X5, null, zm4Var);
                    f09Var = zm4Var;
                }
                return new bb9(view);
            }
            f09 f09Var3 = new f09(context, null);
            f09Var3.Q0 = true;
            f09Var3.I0 = true;
            f09Var = f09Var3;
        }
        view = f09Var;
        return new bb9(view);
    }
}
