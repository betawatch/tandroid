// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class o3a extends jf9 {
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
    public v3a f;
    public xo6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        v3a v3aVar = this.f;
        int size3 = v3aVar.e.size();
        ArrayList arrayList = v3aVar.j;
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
        return v3aVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
        timer2.schedule(new d03(this, str, (byte) 3), 200L, 300L);
    }

    @Override // of9
    public final int b() {
        v3a v3aVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = v3aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = v3aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // of9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof ex2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int C1;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                id5 id5Var = (id5) view;
                if (i == this.N) {
                    id5Var.setText(ki6.M0(2131748749, null));
                    return;
                } else if (E(i) == null) {
                    id5Var.setText(ki6.M0(2131749194, null));
                    return;
                } else {
                    id5Var.setText(ki6.M0(2131746848, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    ex2 ex2Var = (ex2) E(i);
                    ((t39) view).w(ex2Var, null, hx2.m(0, ex2Var.i, ex2Var.j), emb.l(new StringBuilder("+"), (String) ex2Var.g.get(0), sf8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            tfe tfeVar = (tfe) view;
            tfeVar.g(-1, aje.i6);
            tfeVar.k(ki6.a0(null, null, 2131754445, sf8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof qzc) {
                qzc qzcVar = (qzc) tLObject;
                str = n6f.p(qzcVar);
                if (str != null && this.M != null && !str.toLowerCase().contains(this.M.toLowerCase()) && qzcVar.usernames != null) {
                    for (int i3 = 0; i3 < qzcVar.usernames.size(); i3++) {
                        g1d g1dVar = qzcVar.usernames.get(i3);
                        if (g1dVar != null && g1dVar.active && g1dVar.username.toLowerCase().contains(this.M.toLowerCase())) {
                            str = g1dVar.username;
                        }
                    }
                }
                j = qzcVar.id;
                z = qzcVar.self;
            } else if (tLObject instanceof tub) {
                tub tubVar = (tub) tLObject;
                str = pe2.K(tubVar, false);
                j = tubVar.id;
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
                            spannableStringBuilder.setSpan(new at4(aje.k6, null), C1, length + C1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                t39 t39Var = (t39) view;
                if (z) {
                }
                t39Var.w(tLObject, null, charSequence, charSequence2, false, z);
                t39Var.v(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                t39 t39Var2 = (t39) view;
                if (z) {
                    charSequence = ki6.M0(2131745463, null);
                }
                t39Var2.w(tLObject, null, charSequence, charSequence2, false, z);
                t39Var2.v(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            t39 t39Var22 = (t39) view;
            if (z) {
            }
            t39Var22.w(tLObject, null, charSequence, charSequence2, false, z);
            t39Var22.v(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        t39 t39Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            t39 t39Var2 = new t39(context, null);
            t39Var2.Q0 = true;
            t39Var2.I0 = true;
            t39Var = t39Var2;
        } else if (i == 1) {
            id5 id5Var = new id5(26, null, context);
            id5Var.setNoBackground(true);
            t39Var = id5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new g82(context, (byte) 24);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new tfe(16, context, false);
                } else {
                    kp4 kp4Var = new kp4(context, null);
                    kp4Var.setIsSingleCell(true);
                    kp4Var.setViewType(29);
                    cke.h(aje.X5, null, kp4Var);
                    t39Var = kp4Var;
                }
                return new ue9(view);
            }
            t39 t39Var3 = new t39(context, null);
            t39Var3.Q0 = true;
            t39Var3.I0 = true;
            t39Var = t39Var3;
        }
        view = t39Var;
        return new ue9(view);
    }
}
