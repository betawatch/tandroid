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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dk5 extends fg9 {
    public final Context c;
    public final s4a d;
    public bk5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ ek5 x;

    public dk5(ek5 ek5Var, Context context) {
        this.x = ek5Var;
        this.c = context;
        s4a s4aVar = new s4a(true);
        this.d = s4aVar;
        s4aVar.a = new ck5(this);
    }

    @Override // lg9
    public final void A(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof hq6) {
            ((hq6) view).a();
        }
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        View view = hh9Var.a;
        return !((view instanceof hq6) && this.x.V1.contains(Long.valueOf(((hq6) view).getUserId()))) && hh9Var.f == 0;
    }

    @Override // lg9
    public final int b() {
        return this.f;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // lg9
    public final void f() {
        this.f = 1;
        s4a s4aVar = this.d;
        int size = s4aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = s4aVar.e.size();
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        s4a s4aVar = this.d;
        ArrayList arrayList = s4aVar.e;
        ArrayList arrayList2 = s4aVar.g;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                yb5 yb5Var = (yb5) view;
                if (i == this.s) {
                    yb5Var.setText(ki6.M0(2131752343, null));
                    return;
                } else {
                    if (i == this.w) {
                        yb5Var.setText(ki6.M0(2131749273, null));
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
                ek5 ek5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = oj7.s1(ek5Var.a).X1(Long.valueOf(db7.C1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = oj7.s1(ek5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = wlc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = s4aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = s4aVar.c;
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
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(gyb.v0(null, gyb.Yg, false)), B1, length + B1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                cg4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = wlc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int B12 = bm.B1(r, str);
                            if (B12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(gyb.v0(null, gyb.Yg, false)), B12, str.length() + B12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        hq6 hq6Var = (hq6) view;
                        hq6Var.setTag(Integer.valueOf(i));
                        hq6Var.setCustomImageVisible(ek5Var.V1.contains(Long.valueOf(X1.id)));
                        hq6Var.c(X1, spannableStringBuilder, p, false);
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
                hq6 hq6Var2 = (hq6) view;
                hq6Var2.setTag(Integer.valueOf(i));
                hq6Var2.setCustomImageVisible(ek5Var.V1.contains(Long.valueOf(X1.id)));
                hq6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                ek5 ek5Var2 = this.x;
                if (z) {
                }
                String p2 = wlc.p(X1);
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
                hq6 hq6Var22 = (hq6) view;
                hq6Var22.setTag(Integer.valueOf(i));
                hq6Var22.setCustomImageVisible(ek5Var2.V1.contains(Long.valueOf(X1.id)));
                hq6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        ek5 ek5Var22 = this.x;
        if (z) {
        }
        String p22 = wlc.p(X1);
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
        hq6 hq6Var222 = (hq6) view;
        hq6Var222.setTag(Integer.valueOf(i));
        hq6Var222.setCustomImageVisible(ek5Var22.V1.contains(Long.valueOf(X1.id)));
        hq6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, yb5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        hq6 hq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? yb5Var = new yb5(context, null);
                izb.h(gyb.Sg, null, yb5Var);
                yb5Var.setTextColor(gyb.zh);
                hq6Var = yb5Var;
            } else if (i != 2) {
                hq6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new tg9(-1, bm.M(56.0f)));
                hq6Var = view;
            }
        } else {
            hq6 hq6Var2 = new hq6(this.c, 2, 2, false, null);
            hq6Var2.setCustomRightImage(R.drawable.msg_invited);
            hq6Var2.setNameColor(gyb.v0(null, gyb.Wg, false));
            int v0 = gyb.v0(null, gyb.Ug, false);
            int v02 = gyb.v0(null, gyb.Yg, false);
            hq6Var2.P = true;
            hq6Var2.I = v0;
            hq6Var2.J = v02;
            hq6Var2.setDividerColor(gyb.ch);
            hq6Var = hq6Var2;
        }
        return new qf9(hq6Var);
    }
}
