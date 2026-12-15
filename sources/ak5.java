// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ak5 extends cg9 {
    public final Context c;
    public final p4a d;
    public yj5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ bk5 x;

    public ak5(bk5 bk5Var, Context context) {
        this.x = bk5Var;
        this.c = context;
        p4a p4aVar = new p4a(true);
        this.d = p4aVar;
        p4aVar.a = new zj5(this);
    }

    @Override // ig9
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof eq6) {
            ((eq6) view).a();
        }
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        View view = eh9Var.a;
        return !((view instanceof eq6) && this.x.V1.contains(Long.valueOf(((eq6) view).getUserId()))) && eh9Var.f == 0;
    }

    @Override // ig9
    public final int b() {
        return this.f;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // ig9
    public final void f() {
        this.f = 1;
        p4a p4aVar = this.d;
        int size = p4aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = p4aVar.e.size();
        if (size2 != 0) {
            int i2 = this.f;
            this.w = i2;
            this.f = size2 + 1 + i2;
        } else {
            this.w = -1;
        }
        int i3 = this.f;
        this.f = i3 + 1;
        this.r = i3;
        super.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006e  */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        p4a p4aVar = this.d;
        ArrayList arrayList = p4aVar.e;
        ArrayList arrayList2 = p4aVar.g;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                ub5 ub5Var = (ub5) view;
                if (i == this.s) {
                    ub5Var.setText(hi6.M0(2131752343, null));
                    return;
                } else {
                    if (i == this.w) {
                        ub5Var.setText(hi6.M0(2131749273, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i3 = this.s;
        if (i3 >= 0 && i > i3) {
            if (i < arrayList2.size() + i3 + 1) {
                tLObject = (TLObject) arrayList2.get((i - this.s) - 1);
                z = tLObject instanceof TLRPC.User;
                bk5 bk5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = lj7.s1(bk5Var.a).X1(Long.valueOf(ab7.C1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = lj7.s1(bk5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = rlc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = p4aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = p4aVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int B1 = bm.B1(p, str2);
                                if (B1 != -1) {
                                    int length = str2.length();
                                    if (B1 == 0) {
                                        length++;
                                    } else {
                                        B1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(cyb.v0(null, cyb.Yg, false)), B1, length + B1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                bg4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = rlc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int B12 = bm.B1(r, str);
                            if (B12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(cyb.v0(null, cyb.Yg, false)), B12, str.length() + B12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        eq6 eq6Var = (eq6) view;
                        eq6Var.setTag(Integer.valueOf(i));
                        eq6Var.setCustomImageVisible(bk5Var.V1.contains(Long.valueOf(X1.id)));
                        eq6Var.c(X1, spannableStringBuilder, p, false);
                    }
                    i -= i4;
                }
                str = null;
                z2 = false;
                if (z2) {
                }
                p = null;
                if (str != null) {
                }
                eq6 eq6Var2 = (eq6) view;
                eq6Var2.setTag(Integer.valueOf(i));
                eq6Var2.setCustomImageVisible(bk5Var.V1.contains(Long.valueOf(X1.id)));
                eq6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                bk5 bk5Var2 = this.x;
                if (z) {
                }
                String p2 = rlc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                }
                str = null;
                z2 = false;
                if (z2) {
                }
                p2 = null;
                if (str != null) {
                }
                eq6 eq6Var22 = (eq6) view;
                eq6Var22.setTag(Integer.valueOf(i));
                eq6Var22.setCustomImageVisible(bk5Var2.V1.contains(Long.valueOf(X1.id)));
                eq6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        bk5 bk5Var22 = this.x;
        if (z) {
        }
        String p22 = rlc.p(X1);
        size = arrayList2.size();
        if (size != 0) {
        }
        str = null;
        z2 = false;
        if (z2) {
        }
        p22 = null;
        if (str != null) {
        }
        eq6 eq6Var222 = (eq6) view;
        eq6Var222.setTag(Integer.valueOf(i));
        eq6Var222.setCustomImageVisible(bk5Var22.V1.contains(Long.valueOf(X1.id)));
        eq6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, ub5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        eq6 eq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? ub5Var = new ub5(context, null);
                ezb.h(cyb.Sg, null, ub5Var);
                ub5Var.setTextColor(cyb.zh);
                eq6Var = ub5Var;
            } else if (i != 2) {
                eq6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new qg9(-1, bm.M(56.0f)));
                eq6Var = view;
            }
        } else {
            eq6 eq6Var2 = new eq6(this.c, 2, 2, false, null);
            eq6Var2.setCustomRightImage(R.drawable.msg_invited);
            eq6Var2.setNameColor(cyb.v0(null, cyb.Wg, false));
            int v0 = cyb.v0(null, cyb.Ug, false);
            int v02 = cyb.v0(null, cyb.Yg, false);
            eq6Var2.P = true;
            eq6Var2.I = v0;
            eq6Var2.J = v02;
            eq6Var2.setDividerColor(cyb.ch);
            eq6Var = eq6Var2;
        }
        return new nf9(eq6Var);
    }
}
