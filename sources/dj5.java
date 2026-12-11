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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dj5 extends xe9 {
    public final Context c;
    public final g3a d;
    public bj5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ ej5 x;

    public dj5(ej5 ej5Var, Context context) {
        this.x = ej5Var;
        this.c = context;
        g3a g3aVar = new g3a(true);
        this.d = g3aVar;
        g3aVar.a = new cj5(this);
    }

    @Override // df9
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        View view = zf9Var.a;
        return !((view instanceof ip6) && this.x.V1.contains(Long.valueOf(((ip6) view).getUserId()))) && zf9Var.f == 0;
    }

    @Override // df9
    public final int b() {
        return this.f;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // df9
    public final void f() {
        this.f = 1;
        g3a g3aVar = this.d;
        int size = g3aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = g3aVar.e.size();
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
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        g3a g3aVar = this.d;
        ArrayList arrayList = g3aVar.e;
        ArrayList arrayList2 = g3aVar.g;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                ab5 ab5Var = (ab5) view;
                if (i == this.s) {
                    ab5Var.setText(jh6.M0(2131752343, null));
                    return;
                } else {
                    if (i == this.w) {
                        ab5Var.setText(jh6.M0(2131749282, null));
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
                ej5 ej5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = li7.s1(ej5Var.a).X1(Long.valueOf(ca7.C1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = li7.s1(ej5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = rjc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = g3aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = g3aVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int B1 = am.B1(p, str2);
                                if (B1 != -1) {
                                    int length = str2.length();
                                    if (B1 == 0) {
                                        length++;
                                    } else {
                                        B1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(jwb.x0(null, jwb.eh, false)), B1, length + B1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                lf4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = rjc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int B12 = am.B1(r, str);
                            if (B12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(jwb.x0(null, jwb.eh, false)), B12, str.length() + B12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        ip6 ip6Var = (ip6) view;
                        ip6Var.setTag(Integer.valueOf(i));
                        ip6Var.setCustomImageVisible(ej5Var.V1.contains(Long.valueOf(X1.id)));
                        ip6Var.c(X1, spannableStringBuilder, p, false);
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
                ip6 ip6Var2 = (ip6) view;
                ip6Var2.setTag(Integer.valueOf(i));
                ip6Var2.setCustomImageVisible(ej5Var.V1.contains(Long.valueOf(X1.id)));
                ip6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                ej5 ej5Var2 = this.x;
                if (z) {
                }
                String p2 = rjc.p(X1);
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
                ip6 ip6Var22 = (ip6) view;
                ip6Var22.setTag(Integer.valueOf(i));
                ip6Var22.setCustomImageVisible(ej5Var2.V1.contains(Long.valueOf(X1.id)));
                ip6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        ej5 ej5Var22 = this.x;
        if (z) {
        }
        String p22 = rjc.p(X1);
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
        ip6 ip6Var222 = (ip6) view;
        ip6Var222.setTag(Integer.valueOf(i));
        ip6Var222.setCustomImageVisible(ej5Var22.V1.contains(Long.valueOf(X1.id)));
        ip6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [ab5, android.view.View] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ip6 ip6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? ab5Var = new ab5(context, null);
                hxb.h(jwb.Yg, null, ab5Var);
                ab5Var.setTextColor(jwb.Fh);
                ip6Var = ab5Var;
            } else if (i != 2) {
                ip6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new lf9(-1, am.M(56.0f)));
                ip6Var = view;
            }
        } else {
            ip6 ip6Var2 = new ip6(this.c, 2, 2, false, null);
            ip6Var2.setCustomRightImage(R.drawable.msg_invited);
            ip6Var2.setNameColor(jwb.x0(null, jwb.ch, false));
            int x0 = jwb.x0(null, jwb.ah, false);
            int x02 = jwb.x0(null, jwb.eh, false);
            ip6Var2.P = true;
            ip6Var2.I = x0;
            ip6Var2.J = x02;
            ip6Var2.setDividerColor(jwb.ih);
            ip6Var = ip6Var2;
        }
        return new ie9(ip6Var);
    }
}
