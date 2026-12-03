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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kh5 extends kc9 {
    public final Context c;
    public final b1a d;
    public ih5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ lh5 x;

    public kh5(lh5 lh5Var, Context context) {
        this.x = lh5Var;
        this.c = context;
        b1a b1aVar = new b1a(true);
        this.d = b1aVar;
        b1aVar.a = new jh5(this);
    }

    @Override // rc9
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        View view = od9Var.a;
        return !((view instanceof kn6) && this.x.V1.contains(Long.valueOf(((kn6) view).getUserId()))) && od9Var.f == 0;
    }

    @Override // rc9
    public final int b() {
        return this.f;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // rc9
    public final void f() {
        this.f = 1;
        b1a b1aVar = this.d;
        int size = b1aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = b1aVar.e.size();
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
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        b1a b1aVar = this.d;
        ArrayList arrayList = b1aVar.e;
        ArrayList arrayList2 = b1aVar.g;
        int i2 = od9Var.f;
        View view = od9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                g95 g95Var = (g95) view;
                if (i == this.s) {
                    g95Var.setText(of6.M0(2131752341, null));
                    return;
                } else {
                    if (i == this.w) {
                        g95Var.setText(of6.M0(2131749298, null));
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
                lh5 lh5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = yg7.s1(lh5Var.a).X1(Long.valueOf(s87.B1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = yg7.s1(lh5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = lhc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = b1aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = b1aVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int z1 = ol.z1(p, str2);
                                if (z1 != -1) {
                                    int length = str2.length();
                                    if (z1 == 0) {
                                        length++;
                                    } else {
                                        z1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(wtb.w0(null, wtb.gh, false)), z1, length + z1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                ue4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = lhc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int z12 = ol.z1(r, str);
                            if (z12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(wtb.w0(null, wtb.gh, false)), z12, str.length() + z12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        kn6 kn6Var = (kn6) view;
                        kn6Var.setTag(Integer.valueOf(i));
                        kn6Var.setCustomImageVisible(lh5Var.V1.contains(Long.valueOf(X1.id)));
                        kn6Var.c(X1, spannableStringBuilder, p, false);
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
                kn6 kn6Var2 = (kn6) view;
                kn6Var2.setTag(Integer.valueOf(i));
                kn6Var2.setCustomImageVisible(lh5Var.V1.contains(Long.valueOf(X1.id)));
                kn6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                lh5 lh5Var2 = this.x;
                if (z) {
                }
                String p2 = lhc.p(X1);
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
                kn6 kn6Var22 = (kn6) view;
                kn6Var22.setTag(Integer.valueOf(i));
                kn6Var22.setCustomImageVisible(lh5Var2.V1.contains(Long.valueOf(X1.id)));
                kn6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        lh5 lh5Var22 = this.x;
        if (z) {
        }
        String p22 = lhc.p(X1);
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
        kn6 kn6Var222 = (kn6) view;
        kn6Var222.setTag(Integer.valueOf(i));
        kn6Var222.setCustomImageVisible(lh5Var22.V1.contains(Long.valueOf(X1.id)));
        kn6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, g95] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        kn6 kn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? g95Var = new g95(context, null);
                uub.h(wtb.ah, null, g95Var);
                g95Var.setTextColor(wtb.Hh);
                kn6Var = g95Var;
            } else if (i != 2) {
                kn6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new ad9(-1, ol.M(56.0f)));
                kn6Var = view;
            }
        } else {
            kn6 kn6Var2 = new kn6(this.c, 2, 2, false, null);
            kn6Var2.setCustomRightImage(R.drawable.msg_invited);
            kn6Var2.setNameColor(wtb.w0(null, wtb.eh, false));
            int w0 = wtb.w0(null, wtb.ch, false);
            int w02 = wtb.w0(null, wtb.gh, false);
            kn6Var2.P = true;
            kn6Var2.I = w0;
            kn6Var2.J = w02;
            kn6Var2.setDividerColor(wtb.kh);
            kn6Var = kn6Var2;
        }
        return new vb9(kn6Var);
    }
}
