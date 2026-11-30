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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pe5 extends k99 {
    public final Context c;
    public final cy9 d;
    public ne5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ qe5 x;

    public pe5(qe5 qe5Var, Context context) {
        this.x = qe5Var;
        this.c = context;
        cy9 cy9Var = new cy9(true);
        this.d = cy9Var;
        cy9Var.a = new oe5(this);
    }

    @Override // r99
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        View view = na9Var.a;
        return !((view instanceof qk6) && this.x.Z1.contains(Long.valueOf(((qk6) view).getUserId()))) && na9Var.f == 0;
    }

    @Override // r99
    public final int b() {
        return this.f;
    }

    @Override // r99
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // r99
    public final void f() {
        this.f = 1;
        cy9 cy9Var = this.d;
        int size = cy9Var.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = cy9Var.e.size();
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
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        cy9 cy9Var = this.d;
        ArrayList arrayList = cy9Var.e;
        ArrayList arrayList2 = cy9Var.g;
        int i2 = na9Var.f;
        View view = na9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                m65 m65Var = (m65) view;
                if (i == this.s) {
                    m65Var.setText(sc6.M0(2131752341, null));
                    return;
                } else {
                    if (i == this.w) {
                        m65Var.setText(sc6.M0(2131749298, null));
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
                qe5 qe5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = ce7.s1(qe5Var.a).X1(Long.valueOf(y57.B1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = ce7.s1(qe5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = cec.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = cy9Var.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = cy9Var.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int z1 = gl.z1(p, str2);
                                if (z1 != -1) {
                                    int length = str2.length();
                                    if (z1 == 0) {
                                        length++;
                                    } else {
                                        z1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(pqb.w0(null, pqb.gh, false)), z1, length + z1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                yc4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = cec.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int z12 = gl.z1(r, str);
                            if (z12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(pqb.w0(null, pqb.gh, false)), z12, str.length() + z12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        qk6 qk6Var = (qk6) view;
                        qk6Var.setTag(Integer.valueOf(i));
                        qk6Var.setCustomImageVisible(qe5Var.Z1.contains(Long.valueOf(X1.id)));
                        qk6Var.c(X1, spannableStringBuilder, p, false);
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
                qk6 qk6Var2 = (qk6) view;
                qk6Var2.setTag(Integer.valueOf(i));
                qk6Var2.setCustomImageVisible(qe5Var.Z1.contains(Long.valueOf(X1.id)));
                qk6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                qe5 qe5Var2 = this.x;
                if (z) {
                }
                String p2 = cec.p(X1);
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
                qk6 qk6Var22 = (qk6) view;
                qk6Var22.setTag(Integer.valueOf(i));
                qk6Var22.setCustomImageVisible(qe5Var2.Z1.contains(Long.valueOf(X1.id)));
                qk6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        qe5 qe5Var22 = this.x;
        if (z) {
        }
        String p22 = cec.p(X1);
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
        qk6 qk6Var222 = (qk6) view;
        qk6Var222.setTag(Integer.valueOf(i));
        qk6Var222.setCustomImageVisible(qe5Var22.Z1.contains(Long.valueOf(X1.id)));
        qk6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, m65] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        qk6 qk6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? m65Var = new m65(context, null);
                nrb.h(pqb.ah, null, m65Var);
                m65Var.setTextColor(pqb.Hh);
                qk6Var = m65Var;
            } else if (i != 2) {
                qk6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new z99(-1, gl.M(56.0f)));
                qk6Var = view;
            }
        } else {
            qk6 qk6Var2 = new qk6(this.c, 2, 2, false, null);
            qk6Var2.setCustomRightImage(R.drawable.msg_invited);
            qk6Var2.setNameColor(pqb.w0(null, pqb.eh, false));
            int w0 = pqb.w0(null, pqb.ch, false);
            int w02 = pqb.w0(null, pqb.gh, false);
            qk6Var2.P = true;
            qk6Var2.I = w0;
            qk6Var2.J = w02;
            qk6Var2.setDividerColor(pqb.kh);
            qk6Var = qk6Var2;
        }
        return new v89(qk6Var);
    }
}
