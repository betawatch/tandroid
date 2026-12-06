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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ai5 extends be9 {
    public final Context c;
    public final u2a d;
    public yh5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ bi5 x;

    public ai5(bi5 bi5Var, Context context) {
        this.x = bi5Var;
        this.c = context;
        u2a u2aVar = new u2a(true);
        this.d = u2aVar;
        u2aVar.a = new zh5(this);
    }

    @Override // ie9
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        View view = ef9Var.a;
        return !((view instanceof co6) && this.x.V1.contains(Long.valueOf(((co6) view).getUserId()))) && ef9Var.f == 0;
    }

    @Override // ie9
    public final int b() {
        return this.f;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // ie9
    public final void f() {
        this.f = 1;
        u2a u2aVar = this.d;
        int size = u2aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = u2aVar.e.size();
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
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        u2a u2aVar = this.d;
        ArrayList arrayList = u2aVar.e;
        ArrayList arrayList2 = u2aVar.g;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                w95 w95Var = (w95) view;
                if (i == this.s) {
                    w95Var.setText(fg6.M0(2131752342, null));
                    return;
                } else {
                    if (i == this.w) {
                        w95Var.setText(fg6.M0(2131749299, null));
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
                bi5 bi5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = qh7.s1(bi5Var.a).X1(Long.valueOf(k97.C1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = qh7.s1(bi5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = ijc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = u2aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = u2aVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int A1 = ul.A1(p, str2);
                                if (A1 != -1) {
                                    int length = str2.length();
                                    if (A1 == 0) {
                                        length++;
                                    } else {
                                        A1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(svb.x0(null, svb.eh, false)), A1, length + A1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                if4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = ijc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int A12 = ul.A1(r, str);
                            if (A12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(svb.x0(null, svb.eh, false)), A12, str.length() + A12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        co6 co6Var = (co6) view;
                        co6Var.setTag(Integer.valueOf(i));
                        co6Var.setCustomImageVisible(bi5Var.V1.contains(Long.valueOf(X1.id)));
                        co6Var.c(X1, spannableStringBuilder, p, false);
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
                co6 co6Var2 = (co6) view;
                co6Var2.setTag(Integer.valueOf(i));
                co6Var2.setCustomImageVisible(bi5Var.V1.contains(Long.valueOf(X1.id)));
                co6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                bi5 bi5Var2 = this.x;
                if (z) {
                }
                String p2 = ijc.p(X1);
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
                co6 co6Var22 = (co6) view;
                co6Var22.setTag(Integer.valueOf(i));
                co6Var22.setCustomImageVisible(bi5Var2.V1.contains(Long.valueOf(X1.id)));
                co6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        bi5 bi5Var22 = this.x;
        if (z) {
        }
        String p22 = ijc.p(X1);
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
        co6 co6Var222 = (co6) view;
        co6Var222.setTag(Integer.valueOf(i));
        co6Var222.setCustomImageVisible(bi5Var22.V1.contains(Long.valueOf(X1.id)));
        co6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, w95] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        co6 co6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? w95Var = new w95(context, null);
                qwb.h(svb.Yg, null, w95Var);
                w95Var.setTextColor(svb.Fh);
                co6Var = w95Var;
            } else if (i != 2) {
                co6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new qe9(-1, ul.M(56.0f)));
                co6Var = view;
            }
        } else {
            co6 co6Var2 = new co6(this.c, 2, 2, false, null);
            co6Var2.setCustomRightImage(R.drawable.msg_invited);
            co6Var2.setNameColor(svb.x0(null, svb.ch, false));
            int x0 = svb.x0(null, svb.ah, false);
            int x02 = svb.x0(null, svb.eh, false);
            co6Var2.P = true;
            co6Var2.I = x0;
            co6Var2.J = x02;
            co6Var2.setDividerColor(svb.ih);
            co6Var = co6Var2;
        }
        return new md9(co6Var);
    }
}
