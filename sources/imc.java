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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class imc extends lf9 {
    public final Context c;
    public final p4a f;
    public Runnable h;
    public boolean n;
    public final int s;
    public final /* synthetic */ UsersSelectActivity w;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public imc(UsersSelectActivity usersSelectActivity, Context context) {
        this.w = usersSelectActivity;
        this.c = context;
        if (usersSelectActivity.G) {
            this.s = 0;
        } else {
            byte b = usersSelectActivity.y;
            if (b == 2) {
                this.s = (!usersSelectActivity.J ? 1 : 0) + 5;
            } else if (b != 0) {
                this.s = 0;
            } else if (usersSelectActivity.K) {
                this.s = 7;
            } else {
                this.s = 5;
            }
        }
        byte b2 = usersSelectActivity.y;
        boolean z = b2 != 2 || usersSelectActivity.I;
        boolean z2 = b2 != 2;
        ArrayList arrayList = usersSelectActivity.getMessagesController().y;
        int size = arrayList.size();
        int i = 0;
        boolean z3 = false;
        while (i < size) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!si3.B(dialog.id)) {
                if (si3.D(dialog.id)) {
                    TLRPC.User X1 = usersSelectActivity.getMessagesController().X1(Long.valueOf(dialog.id));
                    if (X1 != null && ((usersSelectActivity.H || !rlc.D(X1)) && (!X1.bot || z))) {
                        this.r.add(X1);
                        if (rlc.D(X1)) {
                            z3 = true;
                        }
                    }
                } else {
                    TLRPC.Chat M0 = usersSelectActivity.getMessagesController().M0(Long.valueOf(-dialog.id));
                    if (z2 && M0 != null) {
                        this.r.add(M0);
                    }
                }
            }
            i++;
            z3 = z3;
        }
        if (!z3 && usersSelectActivity.H) {
            this.r.add(0, usersSelectActivity.getMessagesController().X1(Long.valueOf(usersSelectActivity.getUserConfig().n)));
        }
        p4a p4aVar = new p4a(false);
        this.f = p4aVar;
        p4aVar.p = false;
        p4aVar.a = new d3c(this, (byte) 8);
    }

    @Override // ig9
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof jj5) {
            ((jj5) view).a.getImageReceiver().c();
        }
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 1;
    }

    @Override // lf9
    public final String F(int i) {
        return null;
    }

    @Override // lf9
    public final void G(dg9 dg9Var, float f, int[] iArr) {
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
        boolean z = b != 2 || usersSelectActivity.I;
        boolean z2 = b != 2;
        if (str != null) {
            sr3 sr3Var = Utilities.g;
            hmc hmcVar = new hmc(this, str, z2, z, (byte) 0);
            this.h = hmcVar;
            sr3Var.c(hmcVar, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.f.f(null, null);
        this.f.g(null, true, false, false, false, 0L, false, 0, 0);
        f();
    }

    @Override // ig9
    public final int b() {
        if (this.n) {
            int size = this.d.size();
            p4a p4aVar = this.f;
            return p4aVar.e.size() + p4aVar.d.size() + size;
        }
        UsersSelectActivity usersSelectActivity = this.w;
        int i = 0;
        if (!usersSelectActivity.G) {
            byte b = usersSelectActivity.y;
            if (b == 2) {
                i = (!usersSelectActivity.J ? 1 : 0) + 3;
            } else if (b == 0) {
                i = usersSelectActivity.K ? 7 : 5;
            }
        }
        return this.r.size() + i;
    }

    @Override // ig9
    public final int d(int i) {
        byte b;
        if (!this.n) {
            UsersSelectActivity usersSelectActivity = this.w;
            if (!usersSelectActivity.G ? !((b = usersSelectActivity.y) != 2 ? b != 0 || (!usersSelectActivity.K ? !(i == 0 || i == 4) : !(i == 0 || i == 6)) : i != 0 && i != (!usersSelectActivity.J ? 1 : 0) + 4) : i == 0) {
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
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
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
        p4a p4aVar = this.f;
        ArrayList arrayList = p4aVar.d;
        ArrayList arrayList2 = p4aVar.e;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        UsersSelectActivity usersSelectActivity = this.w;
        int i3 = 2;
        if (i2 != 1) {
            if (i2 == 2) {
                ub5 ub5Var = (ub5) view;
                if (i != 0 || usersSelectActivity.G) {
                    ub5Var.setText(hi6.M0(2131750755, null));
                    return;
                } else {
                    ub5Var.setText(hi6.M0(2131750756, null));
                    return;
                }
            }
            return;
        }
        jj5 jj5Var = (jj5) view;
        if (this.n) {
            int size = this.d.size();
            int size2 = arrayList2.size();
            int size3 = arrayList.size();
            obj = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i >= (size2 + size) + size3) ? null : arrayList2.get((i - size) - size3) : arrayList.get(i - size) : this.d.get(i);
            if (obj != null) {
                String K = obj instanceof TLRPC.User ? ((TLRPC.User) obj).username : bf2.K((TLRPC.Chat) obj, false);
                if (i < size) {
                    charSequence = (CharSequence) this.e.get(i);
                    if (charSequence != null && !TextUtils.isEmpty(K)) {
                        if (charSequence.toString().startsWith("@" + K)) {
                            K = charSequence;
                        }
                    }
                    spannableStringBuilder = null;
                    j = obj instanceof TLRPC.User ? ((TLRPC.User) obj).id : obj instanceof TLRPC.Chat ? -((TLRPC.Chat) obj).id : 0L;
                    b = usersSelectActivity.y;
                    if (b != 2) {
                        if (b != 0) {
                            j2 = 0;
                            int i4 = usersSelectActivity.getMessagesController().T.f(j) != null ? ((TLRPC.Dialog) usersSelectActivity.getMessagesController().T.f(j)).ttl_period : 0;
                            if (i4 > 0) {
                                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                spannableStringBuilder5.append((CharSequence) "d");
                                spannableStringBuilder5.setSpan(new ip2(R.drawable.msg_mini_fireon, 0), 0, 1, 0);
                                spannableStringBuilder5.append((CharSequence) hi6.a0(null, null, 2131753862, hi6.c0(i4)).toLowerCase());
                                z3 = true;
                                spannableStringBuilder4 = spannableStringBuilder5;
                            } else {
                                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
                                spannableStringBuilder6.append((CharSequence) "d");
                                spannableStringBuilder6.setSpan(new ip2(R.drawable.msg_mini_fireoff, 0), 0, 1, 0);
                                spannableStringBuilder6.append((CharSequence) hi6.M0(2131753847, null));
                                spannableStringBuilder4 = spannableStringBuilder6;
                                z3 = false;
                            }
                            if (obj instanceof TLRPC.Chat) {
                                boolean z4 = z3;
                                z2 = bf2.y(13, (TLRPC.Chat) obj);
                                z = z4;
                                spannableStringBuilder3 = spannableStringBuilder4;
                                if (z2) {
                                    jj5Var.setAlpha(1.0f);
                                } else {
                                    jj5Var.setAlpha(0.5f);
                                }
                                jj5Var.d(obj, charSequence, spannableStringBuilder3);
                                ezb.W(jj5Var.getStatusTextView(), z ? cyb.h6 : cyb.s6, null);
                                if (j != j2) {
                                    jj5Var.c(usersSelectActivity.P.h(j) >= 0, false);
                                    jj5Var.setCheckBoxEnabled(true);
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
                            jj5Var.d(obj, charSequence, spannableStringBuilder3);
                            ezb.W(jj5Var.getStatusTextView(), z ? cyb.h6 : cyb.s6, null);
                            if (j != j2) {
                            }
                        } else if (!this.n) {
                            Paint.FontMetricsInt fontMetricsInt = jj5Var.getStatusTextView().getPaint().getFontMetricsInt();
                            spannableStringBuilder = new SpannableStringBuilder();
                            ArrayList arrayList3 = usersSelectActivity.getMessagesController().I0;
                            int size4 = arrayList3.size();
                            for (int i5 = 0; i5 < size4; i5++) {
                                qi7 qi7Var = (qi7) arrayList3.get(i5);
                                if (qi7Var.a(usersSelectActivity.getAccountInstance(), j)) {
                                    if (spannableStringBuilder.length() > 0) {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                    spannableStringBuilder.append((CharSequence) ab7.E5(qy3.m(new SpannableStringBuilder(qi7Var.b), fontMetricsInt, false, null, 0), qi7Var.c, fontMetricsInt, false));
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
                    jj5Var.d(obj, charSequence, spannableStringBuilder3);
                    ezb.W(jj5Var.getStatusTextView(), z ? cyb.h6 : cyb.s6, null);
                    if (j != j2) {
                    }
                } else if (i > size && !TextUtils.isEmpty(K)) {
                    String str = p4aVar.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                        spannableStringBuilder7.append((CharSequence) "@");
                        spannableStringBuilder7.append((CharSequence) K);
                        int B1 = bm.B1(K, str);
                        if (B1 != -1) {
                            int length = str.length();
                            if (B1 == 0) {
                                length++;
                            } else {
                                B1++;
                            }
                            spannableStringBuilder7.setSpan(new es4(cyb.k6, null), B1, length + B1, 33);
                        }
                        K = spannableStringBuilder7;
                    } catch (Exception unused) {
                    }
                }
                charSequence = null;
                spannableStringBuilder = K;
                if (obj instanceof TLRPC.User) {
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
                jj5Var.d(obj, charSequence, spannableStringBuilder3);
                ezb.W(jj5Var.getStatusTextView(), z ? cyb.h6 : cyb.s6, null);
                if (j != j2) {
                }
            }
        } else {
            int i6 = this.s;
            if (i < i6) {
                String str2 = "non_contacts";
                if (usersSelectActivity.y == 2) {
                    if (i == 1) {
                        M0 = hi6.M0(2131750735, null);
                        str2 = "existing_chats";
                        i3 = 1;
                    } else if (i == 2 && !usersSelectActivity.J) {
                        M0 = hi6.M0(2131750686, null);
                        str2 = "new_chats";
                    } else if (i == (!usersSelectActivity.J ? 1 : 0) + 2) {
                        M0 = hi6.M0(2131750750, null);
                        str2 = "contacts";
                        i3 = 4;
                    } else {
                        M0 = hi6.M0(2131750677, null);
                        i3 = 8;
                    }
                } else if (usersSelectActivity.K) {
                    if (i == 1) {
                        M0 = hi6.M0(2131750750, null);
                        int i7 = lj7.w5;
                        str2 = "contacts";
                        i3 = 1;
                    } else if (i == 2) {
                        M0 = hi6.M0(2131750677, null);
                        int i8 = lj7.w5;
                    } else if (i == 3) {
                        M0 = hi6.M0(2131750733, null);
                        int i9 = lj7.w5;
                        str2 = "groups";
                        i3 = 4;
                    } else if (i == 4) {
                        M0 = hi6.M0(2131750759, null);
                        int i10 = lj7.w5;
                        str2 = "channels";
                        i3 = 8;
                    } else {
                        M0 = hi6.M0(2131750760, null);
                        int i11 = lj7.w5;
                        str2 = "bots";
                        i3 = 16;
                    }
                } else if (i == 1) {
                    M0 = hi6.M0(2131750695, null);
                    int i12 = lj7.w5;
                    str2 = "muted";
                    i3 = 32;
                } else if (i == 2) {
                    M0 = hi6.M0(2131750676, null);
                    int i13 = lj7.w5;
                    str2 = "read";
                    i3 = 64;
                } else {
                    M0 = hi6.M0(2131750763, null);
                    int i14 = lj7.w5;
                    str2 = "archived";
                    i3 = 128;
                }
                jj5Var.d(str2, M0, null);
                jj5Var.c((usersSelectActivity.L & i3) == i3, false);
                jj5Var.setCheckBoxEnabled(true);
                return;
            }
            obj = this.r.get(i - i6);
        }
        charSequence = null;
        spannableStringBuilder = null;
        if (obj instanceof TLRPC.User) {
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
        jj5Var.d(obj, charSequence, spannableStringBuilder3);
        ezb.W(jj5Var.getStatusTextView(), z ? cyb.h6 : cyb.s6, null);
        if (j != j2) {
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return new nf9(i != 1 ? new ub5(context, null) : new jj5(context, 1, 0, true));
    }
}
