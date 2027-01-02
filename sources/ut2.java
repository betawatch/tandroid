// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ut2 extends z79 {
    public int H;
    public int I;
    public ArrayList J;
    public String L;
    public int M;
    public final /* synthetic */ ContactsActivity N;
    public final Context c;
    public final jv9 f;
    public final xj6 h;
    public Timer n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public boolean y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ArrayList K = new ArrayList();
    public final long x = 0;

    public ut2(ContactsActivity contactsActivity, Context context, xj6 xj6Var, boolean z, boolean z2, boolean z3) {
        this.N = contactsActivity;
        this.c = context;
        this.h = xj6Var;
        this.r = z;
        this.s = z2;
        this.w = z3;
        jv9 jv9Var = new jv9(true);
        this.f = jv9Var;
        jv9Var.a = new mq6((Object) this, (byte) 25);
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.K.size();
        jv9 jv9Var = this.f;
        ArrayList arrayList = jv9Var.e;
        int size3 = arrayList.size();
        ArrayList arrayList2 = jv9Var.j;
        int size4 = arrayList2.size();
        if (i >= 0 && i < size) {
            return this.d.get(i);
        }
        int i2 = i - size;
        if (size2 > 0) {
            if (i2 == 0) {
                return null;
            }
            if (i2 > 0 && i2 <= size2) {
                return this.K.get(i2 - 1);
            }
            i2 -= size2 + 1;
        }
        if (i2 >= 0 && i2 < size4) {
            return arrayList2.get(i2);
        }
        int i3 = i2 - size4;
        if (i3 <= 0 || i3 > size3) {
            return null;
        }
        return arrayList.get(i3 - 1);
    }

    public final void F() {
        if (this.y || this.f.e() || b() != 0) {
            return;
        }
        this.N.c.e(false, true);
    }

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        this.d.clear();
        this.K.clear();
        this.e.clear();
        if (this.r) {
            this.f.g(null, true, false, this.s, this.w, this.x, true, 0, 0);
        }
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Timer timer2 = new Timer();
        this.n = timer2;
        timer2.schedule(new qx2(this, str, (byte) 3), 200L, 300L);
    }

    @Override // d89
    public final int b() {
        this.M = -1;
        int size = this.d.size();
        if (!this.K.isEmpty()) {
            this.M = size;
            size += this.K.size() + 1;
        }
        jv9 jv9Var = this.f;
        int size2 = jv9Var.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = jv9Var.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // d89
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof tu2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int C1;
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                u85 u85Var = (u85) view;
                if (i == this.M) {
                    u85Var.setText(md6.M0(2131748749, null));
                    return;
                } else if (E(i) == null) {
                    u85Var.setText(md6.M0(2131749194, null));
                    return;
                } else {
                    u85Var.setText(md6.M0(2131746815, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    tu2 tu2Var = (tu2) E(i);
                    ((ww8) view).v(tu2Var, null, wu2.m(0, tu2Var.i, tu2Var.j), dja.l(new StringBuilder("+"), (String) tu2Var.g.get(0), x98.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            wre wreVar = (wre) view;
            wreVar.g(-1, eve.i6);
            wreVar.k(md6.a0(null, null, 2131754445, x98.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof w8d) {
                w8d w8dVar = (w8d) tLObject;
                str = hif.p(w8dVar);
                if (str != null && this.L != null && !str.toLowerCase().contains(this.L.toLowerCase()) && w8dVar.usernames != null) {
                    for (int i3 = 0; i3 < w8dVar.usernames.size(); i3++) {
                        wad wadVar = w8dVar.usernames.get(i3);
                        if (wadVar != null && wadVar.active && wadVar.username.toLowerCase().contains(this.L.toLowerCase())) {
                            str = wadVar.username;
                        }
                    }
                }
                j = w8dVar.id;
                z = w8dVar.self;
            } else if (tLObject instanceof jlb) {
                jlb jlbVar = (jlb) tLObject;
                str = lc2.K(false, jlbVar);
                j = jlbVar.id;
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
                            spannableStringBuilder.setSpan(new to4(eve.k6, null), C1, length + C1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                ww8 ww8Var = (ww8) view;
                if (z) {
                }
                ww8Var.v(tLObject, null, charSequence, charSequence2, false, z);
                ww8Var.u(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                ww8 ww8Var2 = (ww8) view;
                if (z) {
                    charSequence = md6.M0(2131745430, null);
                }
                ww8Var2.v(tLObject, null, charSequence, charSequence2, false, z);
                ww8Var2.u(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            ww8 ww8Var22 = (ww8) view;
            if (z) {
            }
            ww8Var22.v(tLObject, null, charSequence, charSequence2, false, z);
            ww8Var22.u(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        ww8 ww8Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            ww8 ww8Var2 = new ww8(context, null);
            ww8Var2.Q0 = true;
            ww8Var2.I0 = true;
            ww8Var = ww8Var2;
        } else if (i == 1) {
            u85 u85Var = new u85(26, null, context);
            u85Var.setNoBackground(true);
            ww8Var = u85Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new m62(context, (byte) 24);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new wre(16, context, false);
                } else {
                    fl4 fl4Var = new fl4(context, null);
                    fl4Var.setIsSingleCell(true);
                    fl4Var.setViewType(29);
                    fwe.h(eve.X5, null, fl4Var);
                    ww8Var = fl4Var;
                }
                return new k79(view);
            }
            ww8 ww8Var3 = new ww8(context, null);
            ww8Var3.Q0 = true;
            ww8Var3.I0 = true;
            ww8Var = ww8Var3;
        }
        view = ww8Var;
        return new k79(view);
    }
}
