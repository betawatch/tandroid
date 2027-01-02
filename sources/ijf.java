// default package

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ijf extends i79 {
    public final Context c;
    public final jv9 f;
    public Runnable h;
    public boolean n;
    public final int s;
    public final /* synthetic */ UsersSelectActivity w;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public ijf(UsersSelectActivity usersSelectActivity, Context context) {
        this.w = usersSelectActivity;
        this.c = context;
        if (usersSelectActivity.J) {
            this.s = 0;
        } else {
            byte b = usersSelectActivity.y;
            if (b == 2) {
                this.s = (!usersSelectActivity.M ? 1 : 0) + 5;
            } else if (b != 0) {
                this.s = 0;
            } else if (usersSelectActivity.N) {
                this.s = 7;
            } else {
                this.s = 5;
            }
        }
        byte b2 = usersSelectActivity.y;
        boolean z = b2 != 2 || usersSelectActivity.L;
        boolean z2 = b2 != 2;
        ArrayList arrayList = usersSelectActivity.getMessagesController().y;
        int size = arrayList.size();
        int i = 0;
        boolean z3 = false;
        while (i < size) {
            krb krbVar = (krb) arrayList.get(i);
            if (!pth.B(krbVar.id)) {
                if (pth.D(krbVar.id)) {
                    w8d b22 = usersSelectActivity.getMessagesController().b2(Long.valueOf(krbVar.id));
                    if (b22 != null && ((usersSelectActivity.K || !hif.D(b22)) && (!b22.bot || z))) {
                        this.r.add(b22);
                        if (hif.D(b22)) {
                            z3 = true;
                        }
                    }
                } else {
                    jlb O0 = usersSelectActivity.getMessagesController().O0(Long.valueOf(-krbVar.id));
                    if (z2 && O0 != null) {
                        this.r.add(O0);
                    }
                }
            }
            i++;
            z3 = z3;
        }
        if (!z3 && usersSelectActivity.K) {
            this.r.add(0, usersSelectActivity.getMessagesController().b2(Long.valueOf(usersSelectActivity.getUserConfig().n)));
        }
        jv9 jv9Var = new jv9(false);
        this.f = jv9Var;
        jv9Var.p = false;
        jv9Var.a = new d4b(this, (byte) 25);
    }

    @Override // d89
    public final void A(z89 z89Var) {
        View view = z89Var.a;
        if (view instanceof xe5) {
            ((xe5) view).a.getImageReceiver().c();
        }
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.f == 1;
    }

    @Override // i79
    public final String F(int i) {
        return null;
    }

    @Override // i79
    public final void G(a89 a89Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    public final void L(String str) {
        if (this.h != null) {
            Utilities.g.a(this.h);
            this.h = null;
        }
        UsersSelectActivity usersSelectActivity = this.w;
        byte b = usersSelectActivity.y;
        boolean z = b != 2 || usersSelectActivity.L;
        boolean z2 = b != 2;
        if (str != null) {
            kp3 kp3Var = Utilities.g;
            hjf hjfVar = new hjf(this, str, z2, z, (byte) 0);
            this.h = hjfVar;
            kp3Var.c(hjfVar, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.f.f(null, null);
        this.f.g(null, true, false, false, false, 0L, false, 0, 0);
        f();
    }

    @Override // d89
    public final int b() {
        if (this.n) {
            int size = this.d.size();
            jv9 jv9Var = this.f;
            return jv9Var.e.size() + jv9Var.d.size() + size;
        }
        UsersSelectActivity usersSelectActivity = this.w;
        int i = 0;
        if (!usersSelectActivity.J) {
            byte b = usersSelectActivity.y;
            if (b == 2) {
                i = (!usersSelectActivity.M ? 1 : 0) + 3;
            } else if (b == 0) {
                i = usersSelectActivity.N ? 7 : 5;
            }
        }
        return this.r.size() + i;
    }

    @Override // d89
    public final int d(int i) {
        byte b;
        if (!this.n) {
            UsersSelectActivity usersSelectActivity = this.w;
            if (!usersSelectActivity.J ? !((b = usersSelectActivity.y) != 2 ? b != 0 || (!usersSelectActivity.N ? !(i == 0 || i == 4) : !(i == 0 || i == 6)) : i != 0 && i != (!usersSelectActivity.M ? 1 : 0) + 4) : i == 0) {
                return 2;
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d6  */
    /* JADX WARN: Type inference failed for: r5v19 */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        Object obj;
        String M0;
        CharSequence charSequence;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        byte b;
        long j2;
        boolean z;
        SpannableStringBuilder spannableStringBuilder2;
        boolean z2;
        SpannableStringBuilder spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder4;
        boolean z3;
        jv9 jv9Var = this.f;
        ArrayList arrayList = jv9Var.d;
        ArrayList arrayList2 = jv9Var.e;
        int i2 = z89Var.f;
        View view = z89Var.a;
        UsersSelectActivity usersSelectActivity = this.w;
        int i3 = 2;
        if (i2 != 1) {
            if (i2 == 2) {
                u85 u85Var = (u85) view;
                if (i != 0 || usersSelectActivity.J) {
                    u85Var.setText(md6.M0(2131750719, null));
                    return;
                } else {
                    u85Var.setText(md6.M0(2131750720, null));
                    return;
                }
            }
            return;
        }
        xe5 xe5Var = (xe5) view;
        if (this.n) {
            int size = this.d.size();
            int size2 = arrayList2.size();
            int size3 = arrayList.size();
            obj = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i >= (size2 + size) + size3) ? null : arrayList2.get((i - size) - size3) : arrayList.get(i - size) : this.d.get(i);
            if (obj != null) {
                String K = obj instanceof w8d ? ((w8d) obj).username : lc2.K(false, (jlb) obj);
                if (i < size) {
                    charSequence = (CharSequence) this.e.get(i);
                    if (charSequence != null && !TextUtils.isEmpty(K)) {
                        if (charSequence.toString().startsWith("@" + K)) {
                            K = charSequence;
                        }
                    }
                    spannableStringBuilder = null;
                    j = obj instanceof w8d ? ((w8d) obj).id : obj instanceof jlb ? -((jlb) obj).id : 0L;
                    b = usersSelectActivity.y;
                    if (b != 2) {
                        if (b != 0) {
                            j2 = 0;
                            int i4 = usersSelectActivity.getMessagesController().W.f(j) != null ? ((krb) usersSelectActivity.getMessagesController().W.f(j)).ttl_period : 0;
                            if (i4 > 0) {
                                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                spannableStringBuilder5.append((CharSequence) "d");
                                spannableStringBuilder5.setSpan(new jm2(R.drawable.msg_mini_fireon, 0), 0, 1, 0);
                                spannableStringBuilder5.append((CharSequence) md6.a0(null, null, 2131753830, md6.c0(i4)).toLowerCase());
                                z3 = true;
                                spannableStringBuilder4 = spannableStringBuilder5;
                            } else {
                                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
                                spannableStringBuilder6.append((CharSequence) "d");
                                spannableStringBuilder6.setSpan(new jm2(R.drawable.msg_mini_fireoff, 0), 0, 1, 0);
                                spannableStringBuilder6.append((CharSequence) md6.M0(2131753815, null));
                                spannableStringBuilder4 = spannableStringBuilder6;
                                z3 = false;
                            }
                            if (obj instanceof jlb) {
                                boolean z4 = z3;
                                z2 = lc2.y(13, (jlb) obj);
                                z = z4;
                                spannableStringBuilder3 = spannableStringBuilder4;
                                if (z2) {
                                    xe5Var.setAlpha(1.0f);
                                } else {
                                    xe5Var.setAlpha(0.5f);
                                }
                                xe5Var.d(obj, charSequence, spannableStringBuilder3);
                                fwe.W(xe5Var.getStatusTextView(), z ? eve.h6 : eve.s6, null);
                                if (j != j2) {
                                    xe5Var.c(usersSelectActivity.S.h(j) >= 0, false);
                                    xe5Var.setCheckBoxEnabled(true);
                                    return;
                                }
                                return;
                            }
                            z = z3;
                            spannableStringBuilder2 = spannableStringBuilder4;
                            z2 = true;
                            spannableStringBuilder3 = spannableStringBuilder2;
                            if (z2) {
                            }
                            xe5Var.d(obj, charSequence, spannableStringBuilder3);
                            fwe.W(xe5Var.getStatusTextView(), z ? eve.h6 : eve.s6, null);
                            if (j != j2) {
                            }
                        } else if (!this.n) {
                            Paint.FontMetricsInt fontMetricsInt = xe5Var.getStatusTextView().getPaint().getFontMetricsInt();
                            spannableStringBuilder = new SpannableStringBuilder();
                            ArrayList arrayList3 = usersSelectActivity.getMessagesController().L0;
                            int size4 = arrayList3.size();
                            for (int i5 = 0; i5 < size4; i5++) {
                                xc7 xc7Var = (xc7) arrayList3.get(i5);
                                if (xc7Var.a(usersSelectActivity.getAccountInstance(), j)) {
                                    if (spannableStringBuilder.length() > 0) {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                    spannableStringBuilder.append((CharSequence) n57.Q5(lw3.m(new SpannableStringBuilder(xc7Var.b), fontMetricsInt, false, null, 0), xc7Var.c, fontMetricsInt, false));
                                }
                            }
                        }
                    }
                    j2 = 0;
                    z = false;
                    spannableStringBuilder2 = spannableStringBuilder;
                    z2 = true;
                    spannableStringBuilder3 = spannableStringBuilder2;
                    if (z2) {
                    }
                    xe5Var.d(obj, charSequence, spannableStringBuilder3);
                    fwe.W(xe5Var.getStatusTextView(), z ? eve.h6 : eve.s6, null);
                    if (j != j2) {
                    }
                } else if (i > size && !TextUtils.isEmpty(K)) {
                    String str = jv9Var.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                        spannableStringBuilder7.append((CharSequence) "@");
                        spannableStringBuilder7.append((CharSequence) K);
                        int C1 = pm.C1(K, str);
                        if (C1 != -1) {
                            int length = str.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder7.setSpan(new to4(eve.k6, null), C1, length + C1, 33);
                        }
                        K = spannableStringBuilder7;
                    } catch (Exception unused) {
                    }
                }
                charSequence = null;
                spannableStringBuilder = K;
                if (obj instanceof w8d) {
                }
                b = usersSelectActivity.y;
                if (b != 2) {
                }
                j2 = 0;
                z = false;
                spannableStringBuilder2 = spannableStringBuilder;
                z2 = true;
                spannableStringBuilder3 = spannableStringBuilder2;
                if (z2) {
                }
                xe5Var.d(obj, charSequence, spannableStringBuilder3);
                fwe.W(xe5Var.getStatusTextView(), z ? eve.h6 : eve.s6, null);
                if (j != j2) {
                }
            }
        } else {
            int i6 = this.s;
            if (i < i6) {
                String str2 = "non_contacts";
                if (usersSelectActivity.y == 2) {
                    if (i == 1) {
                        M0 = md6.M0(2131750699, null);
                        str2 = "existing_chats";
                        i3 = 1;
                    } else if (i == 2 && !usersSelectActivity.M) {
                        M0 = md6.M0(2131750650, null);
                        str2 = "new_chats";
                    } else if (i == (!usersSelectActivity.M ? 1 : 0) + 2) {
                        M0 = md6.M0(2131750714, null);
                        str2 = "contacts";
                        i3 = 4;
                    } else {
                        M0 = md6.M0(2131750641, null);
                        i3 = 8;
                    }
                } else if (usersSelectActivity.N) {
                    if (i == 1) {
                        M0 = md6.M0(2131750714, null);
                        int i7 = rd7.A5;
                        str2 = "contacts";
                        i3 = 1;
                    } else if (i == 2) {
                        M0 = md6.M0(2131750641, null);
                        int i8 = rd7.A5;
                    } else if (i == 3) {
                        M0 = md6.M0(2131750697, null);
                        int i9 = rd7.A5;
                        str2 = "groups";
                        i3 = 4;
                    } else if (i == 4) {
                        M0 = md6.M0(2131750723, null);
                        int i10 = rd7.A5;
                        str2 = "channels";
                        i3 = 8;
                    } else {
                        M0 = md6.M0(2131750724, null);
                        int i11 = rd7.A5;
                        str2 = "bots";
                        i3 = 16;
                    }
                } else if (i == 1) {
                    M0 = md6.M0(2131750659, null);
                    int i12 = rd7.A5;
                    str2 = "muted";
                    i3 = 32;
                } else if (i == 2) {
                    M0 = md6.M0(2131750640, null);
                    int i13 = rd7.A5;
                    str2 = "read";
                    i3 = 64;
                } else {
                    M0 = md6.M0(2131750727, null);
                    int i14 = rd7.A5;
                    str2 = "archived";
                    i3 = 128;
                }
                xe5Var.d(str2, M0, null);
                xe5Var.c((usersSelectActivity.O & i3) == i3, false);
                xe5Var.setCheckBoxEnabled(true);
                return;
            }
            obj = this.r.get(i - i6);
        }
        charSequence = null;
        spannableStringBuilder = null;
        if (obj instanceof w8d) {
        }
        b = usersSelectActivity.y;
        if (b != 2) {
        }
        j2 = 0;
        z = false;
        spannableStringBuilder2 = spannableStringBuilder;
        z2 = true;
        spannableStringBuilder3 = spannableStringBuilder2;
        if (z2) {
        }
        xe5Var.d(obj, charSequence, spannableStringBuilder3);
        fwe.W(xe5Var.getStatusTextView(), z ? eve.h6 : eve.s6, null);
        if (j != j2) {
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return new k79(i != 1 ? new u85(context, null) : new xe5(context, 1, 0, true));
    }
}
