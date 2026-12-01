// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class e0a extends sb9 {
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public ArrayList I;
    public String J;
    public int K;
    public Context c;
    public ArrayList d;
    public ArrayList e;
    public l0a f;
    public gl6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        l0a l0aVar = this.f;
        int size3 = l0aVar.e.size();
        ArrayList arrayList = l0aVar.j;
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
                return this.I.get(i2 - 1);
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
        return l0aVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        this.d.clear();
        this.I.clear();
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
        timer2.schedule(new mz2(this, str, (byte) 3), 200L, 300L);
    }

    @Override // bc9
    public final int b() {
        l0a l0aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = l0aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = l0aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // bc9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof mw2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int z1;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                n85 n85Var = (n85) view;
                if (i == this.K) {
                    n85Var.setText(ve6.M0(2131748853, null));
                    return;
                } else if (E(i) == null) {
                    n85Var.setText(ve6.M0(2131749298, null));
                    return;
                } else {
                    n85Var.setText(ve6.M0(2131747002, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    mw2 mw2Var = (mw2) E(i);
                    ((tz8) view).y(mw2Var, null, pw2.m(0, mw2Var.i, mw2Var.j), nsb.l(new StringBuilder("+"), (String) mw2Var.g.get(0), ob8.f()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            vpb vpbVar = (vpb) view;
            vpbVar.g(-1, ctb.o6);
            vpbVar.k(ve6.a0(null, null, 2131754445, ob8.f().e("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = ogc.p(user);
                if (str != null && this.J != null && !str.toLowerCase().contains(this.J.toLowerCase()) && user.usernames != null) {
                    for (int i3 = 0; i3 < user.usernames.size(); i3++) {
                        TLRPC.TL_username tL_username = user.usernames.get(i3);
                        if (tL_username != null && tL_username.active && tL_username.username.toLowerCase().contains(this.J.toLowerCase())) {
                            str = tL_username.username;
                        }
                    }
                }
                j = user.id;
                z = user.self;
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                str = ae2.K(chat, false);
                j = chat.id;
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
                        if (str3 != null && (z1 = gl.z1(str, str3)) != -1) {
                            int length = str3.length();
                            if (z1 == 0) {
                                length++;
                            } else {
                                z1++;
                            }
                            spannableStringBuilder.setSpan(new hq4(ctb.q6, null), z1, length + z1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                tz8 tz8Var = (tz8) view;
                if (z) {
                }
                tz8Var.y(tLObject, null, charSequence, charSequence2, false, z);
                tz8Var.x(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                tz8 tz8Var2 = (tz8) view;
                if (z) {
                    charSequence = ve6.M0(2131745621, null);
                }
                tz8Var2.y(tLObject, null, charSequence, charSequence2, false, z);
                tz8Var2.x(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            tz8 tz8Var22 = (tz8) view;
            if (z) {
            }
            tz8Var22.y(tLObject, null, charSequence, charSequence2, false, z);
            tz8Var22.x(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        tz8 tz8Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            tz8 tz8Var2 = new tz8(context, null);
            tz8Var2.O0 = true;
            tz8Var2.G0 = true;
            tz8Var = tz8Var2;
        } else if (i == 1) {
            n85 n85Var = new n85(26, null, context);
            n85Var.setNoBackground(true);
            tz8Var = n85Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new u72(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new vpb(16, context, false);
                } else {
                    sm4 sm4Var = new sm4(context, null);
                    sm4Var.setIsSingleCell(true);
                    sm4Var.setViewType(29);
                    aub.h(ctb.d6, null, sm4Var);
                    tz8Var = sm4Var;
                }
                return new db9(view);
            }
            tz8 tz8Var3 = new tz8(context, null);
            tz8Var3.O0 = true;
            tz8Var3.G0 = true;
            tz8Var = tz8Var3;
        }
        view = tz8Var;
        return new db9(view);
    }
}
