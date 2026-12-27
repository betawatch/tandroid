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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pfe extends xm9 {
    public final Context c;
    public final pca f;
    public Runnable h;
    public boolean n;
    public final int s;
    public final /* synthetic */ UsersSelectActivity w;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public pfe(UsersSelectActivity usersSelectActivity, Context context) {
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
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!cm3.B(dialog.id)) {
                if (cm3.D(dialog.id)) {
                    TLRPC.User b22 = usersSelectActivity.getMessagesController().b2(Long.valueOf(dialog.id));
                    if (b22 != null && ((usersSelectActivity.K || !nee.D(b22)) && (!b22.bot || z))) {
                        this.r.add(b22);
                        if (nee.D(b22)) {
                            z3 = true;
                        }
                    }
                } else {
                    TLRPC.Chat O0 = usersSelectActivity.getMessagesController().O0(Long.valueOf(-dialog.id));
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
        pca pcaVar = new pca(false);
        this.f = pcaVar;
        pcaVar.p = false;
        pcaVar.a = new tjd(this, (byte) 19);
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof bp5) {
            ((bp5) view).a.getImageReceiver().c();
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 1;
    }

    @Override // xm9
    public final String F(int i) {
        return null;
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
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
            iv3 iv3Var = Utilities.g;
            ofe ofeVar = new ofe(this, str, z2, z, (byte) 0);
            this.h = ofeVar;
            iv3Var.c(ofeVar, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.f.f(null, null);
        this.f.g(null, true, false, false, false, 0L, false, 0, 0);
        f();
    }

    @Override // un9
    public final int b() {
        if (this.n) {
            int size = this.d.size();
            pca pcaVar = this.f;
            return pcaVar.e.size() + pcaVar.d.size() + size;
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

    @Override // un9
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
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
        pca pcaVar = this.f;
        ArrayList arrayList = pcaVar.d;
        ArrayList arrayList2 = pcaVar.e;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        UsersSelectActivity usersSelectActivity = this.w;
        int i3 = 2;
        if (i2 != 1) {
            if (i2 == 2) {
                kh5 kh5Var = (kh5) view;
                if (i != 0 || usersSelectActivity.J) {
                    kh5Var.setText(oo6.M0(2131750719, null));
                    return;
                } else {
                    kh5Var.setText(oo6.M0(2131750720, null));
                    return;
                }
            }
            return;
        }
        bp5 bp5Var = (bp5) view;
        if (this.n) {
            int size = this.d.size();
            int size2 = arrayList2.size();
            int size3 = arrayList.size();
            obj = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i >= (size2 + size) + size3) ? null : arrayList2.get((i - size) - size3) : arrayList.get(i - size) : this.d.get(i);
            if (obj != null) {
                String K = obj instanceof TLRPC.User ? ((TLRPC.User) obj).username : xg2.K((TLRPC.Chat) obj, false);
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
                            int i4 = usersSelectActivity.getMessagesController().W.f(j) != null ? ((TLRPC.Dialog) usersSelectActivity.getMessagesController().W.f(j)).ttl_period : 0;
                            if (i4 > 0) {
                                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                spannableStringBuilder5.append((CharSequence) "d");
                                spannableStringBuilder5.setSpan(new gr2(R.drawable.msg_mini_fireon, 0), 0, 1, 0);
                                spannableStringBuilder5.append((CharSequence) oo6.a0(null, null, 2131753830, oo6.c0(i4)).toLowerCase());
                                z3 = true;
                                spannableStringBuilder4 = spannableStringBuilder5;
                            } else {
                                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
                                spannableStringBuilder6.append((CharSequence) "d");
                                spannableStringBuilder6.setSpan(new gr2(R.drawable.msg_mini_fireoff, 0), 0, 1, 0);
                                spannableStringBuilder6.append((CharSequence) oo6.M0(2131753815, null));
                                spannableStringBuilder4 = spannableStringBuilder6;
                                z3 = false;
                            }
                            if (obj instanceof TLRPC.Chat) {
                                boolean z4 = z3;
                                z2 = xg2.y(13, (TLRPC.Chat) obj);
                                z = z4;
                                spannableStringBuilder3 = spannableStringBuilder4;
                                if (z2) {
                                    bp5Var.setAlpha(1.0f);
                                } else {
                                    bp5Var.setAlpha(0.5f);
                                }
                                bp5Var.d(obj, charSequence, spannableStringBuilder3);
                                hrd.W(bp5Var.getStatusTextView(), z ? fqd.h6 : fqd.s6, null);
                                if (j != j2) {
                                    bp5Var.c(usersSelectActivity.S.h(j) >= 0, false);
                                    bp5Var.setCheckBoxEnabled(true);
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
                            bp5Var.d(obj, charSequence, spannableStringBuilder3);
                            hrd.W(bp5Var.getStatusTextView(), z ? fqd.h6 : fqd.s6, null);
                            if (j != j2) {
                            }
                        } else if (!this.n) {
                            Paint.FontMetricsInt fontMetricsInt = bp5Var.getStatusTextView().getPaint().getFontMetricsInt();
                            spannableStringBuilder = new SpannableStringBuilder();
                            ArrayList arrayList3 = usersSelectActivity.getMessagesController().L0;
                            int size4 = arrayList3.size();
                            for (int i5 = 0; i5 < size4; i5++) {
                                cp7 cp7Var = (cp7) arrayList3.get(i5);
                                if (cp7Var.a(usersSelectActivity.getAccountInstance(), j)) {
                                    if (spannableStringBuilder.length() > 0) {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                    spannableStringBuilder.append((CharSequence) hh7.O5(o24.m(new SpannableStringBuilder(cp7Var.b), fontMetricsInt, false, null, 0), cp7Var.c, fontMetricsInt, false));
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
                    bp5Var.d(obj, charSequence, spannableStringBuilder3);
                    hrd.W(bp5Var.getStatusTextView(), z ? fqd.h6 : fqd.s6, null);
                    if (j != j2) {
                    }
                } else if (i > size && !TextUtils.isEmpty(K)) {
                    String str = pcaVar.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                        spannableStringBuilder7.append((CharSequence) "@");
                        spannableStringBuilder7.append((CharSequence) K);
                        int C1 = an.C1(K, str);
                        if (C1 != -1) {
                            int length = str.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder7.setSpan(new yw4(fqd.k6, null), C1, length + C1, 33);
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
                bp5Var.d(obj, charSequence, spannableStringBuilder3);
                hrd.W(bp5Var.getStatusTextView(), z ? fqd.h6 : fqd.s6, null);
                if (j != j2) {
                }
            }
        } else {
            int i6 = this.s;
            if (i < i6) {
                String str2 = "non_contacts";
                if (usersSelectActivity.y == 2) {
                    if (i == 1) {
                        M0 = oo6.M0(2131750699, null);
                        str2 = "existing_chats";
                        i3 = 1;
                    } else if (i == 2 && !usersSelectActivity.M) {
                        M0 = oo6.M0(2131750650, null);
                        str2 = "new_chats";
                    } else if (i == (!usersSelectActivity.M ? 1 : 0) + 2) {
                        M0 = oo6.M0(2131750714, null);
                        str2 = "contacts";
                        i3 = 4;
                    } else {
                        M0 = oo6.M0(2131750641, null);
                        i3 = 8;
                    }
                } else if (usersSelectActivity.N) {
                    if (i == 1) {
                        M0 = oo6.M0(2131750714, null);
                        int i7 = wp7.A5;
                        str2 = "contacts";
                        i3 = 1;
                    } else if (i == 2) {
                        M0 = oo6.M0(2131750641, null);
                        int i8 = wp7.A5;
                    } else if (i == 3) {
                        M0 = oo6.M0(2131750697, null);
                        int i9 = wp7.A5;
                        str2 = "groups";
                        i3 = 4;
                    } else if (i == 4) {
                        M0 = oo6.M0(2131750723, null);
                        int i10 = wp7.A5;
                        str2 = "channels";
                        i3 = 8;
                    } else {
                        M0 = oo6.M0(2131750724, null);
                        int i11 = wp7.A5;
                        str2 = "bots";
                        i3 = 16;
                    }
                } else if (i == 1) {
                    M0 = oo6.M0(2131750659, null);
                    int i12 = wp7.A5;
                    str2 = "muted";
                    i3 = 32;
                } else if (i == 2) {
                    M0 = oo6.M0(2131750640, null);
                    int i13 = wp7.A5;
                    str2 = "read";
                    i3 = 64;
                } else {
                    M0 = oo6.M0(2131750727, null);
                    int i14 = wp7.A5;
                    str2 = "archived";
                    i3 = 128;
                }
                bp5Var.d(str2, M0, null);
                bp5Var.c((usersSelectActivity.O & i3) == i3, false);
                bp5Var.setCheckBoxEnabled(true);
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
        bp5Var.d(obj, charSequence, spannableStringBuilder3);
        hrd.W(bp5Var.getStatusTextView(), z ? fqd.h6 : fqd.s6, null);
        if (j != j2) {
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return new zm9(i != 1 ? new kh5(context, null) : new bp5(context, 1, 0, true));
    }
}
