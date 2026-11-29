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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kf5 extends t99 {
    public final Context c;
    public final ky9 d;
    public if5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ lf5 x;

    public kf5(lf5 lf5Var, Context context) {
        this.x = lf5Var;
        this.c = context;
        ky9 ky9Var = new ky9(true);
        this.d = ky9Var;
        ky9Var.a = new jf5(this);
    }

    @Override // aa9
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        View view = xa9Var.a;
        return !((view instanceof ll6) && this.x.Z1.contains(Long.valueOf(((ll6) view).getUserId()))) && xa9Var.f == 0;
    }

    @Override // aa9
    public final int b() {
        return this.f;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // aa9
    public final void f() {
        this.f = 1;
        ky9 ky9Var = this.d;
        int size = ky9Var.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = ky9Var.e.size();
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
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User Y1;
        int size;
        String str;
        boolean z2;
        int size2;
        ky9 ky9Var = this.d;
        ArrayList arrayList = ky9Var.e;
        ArrayList arrayList2 = ky9Var.g;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                h75 h75Var = (h75) view;
                if (i == this.s) {
                    h75Var.setText(nd6.M0(2131752317, null));
                    return;
                } else {
                    if (i == this.w) {
                        h75Var.setText(nd6.M0(2131749274, null));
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
                lf5 lf5Var = this.x;
                if (z) {
                    Y1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    Y1 = ye7.t1(lf5Var.a).Y1(Long.valueOf(s67.B1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    Y1 = ye7.t1(lf5Var.a).Y1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = nec.p(Y1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = ky9Var.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = ky9Var.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int y1 = hm.y1(p, str2);
                                if (y1 != -1) {
                                    int length = str2.length();
                                    if (y1 == 0) {
                                        length++;
                                    } else {
                                        y1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(brb.w0(null, brb.gh, false)), y1, length + y1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = nec.r(Y1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int y12 = hm.y1(r, str);
                            if (y12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(brb.w0(null, brb.gh, false)), y12, str.length() + y12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        ll6 ll6Var = (ll6) view;
                        ll6Var.setTag(Integer.valueOf(i));
                        ll6Var.setCustomImageVisible(lf5Var.Z1.contains(Long.valueOf(Y1.id)));
                        ll6Var.c(Y1, spannableStringBuilder, p, false);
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
                ll6 ll6Var2 = (ll6) view;
                ll6Var2.setTag(Integer.valueOf(i));
                ll6Var2.setCustomImageVisible(lf5Var.Z1.contains(Long.valueOf(Y1.id)));
                ll6Var2.c(Y1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                lf5 lf5Var2 = this.x;
                if (z) {
                }
                String p2 = nec.p(Y1);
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
                ll6 ll6Var22 = (ll6) view;
                ll6Var22.setTag(Integer.valueOf(i));
                ll6Var22.setCustomImageVisible(lf5Var2.Z1.contains(Long.valueOf(Y1.id)));
                ll6Var22.c(Y1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        lf5 lf5Var22 = this.x;
        if (z) {
        }
        String p22 = nec.p(Y1);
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
        ll6 ll6Var222 = (ll6) view;
        ll6Var222.setTag(Integer.valueOf(i));
        ll6Var222.setCustomImageVisible(lf5Var22.Z1.contains(Long.valueOf(Y1.id)));
        ll6Var222.c(Y1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, h75] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        ll6 ll6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? h75Var = new h75(context, null);
                asb.h(brb.ah, null, h75Var);
                h75Var.setTextColor(brb.Hh);
                ll6Var = h75Var;
            } else if (i != 2) {
                ll6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new ja9(-1, hm.L(56.0f)));
                ll6Var = view;
            }
        } else {
            ll6 ll6Var2 = new ll6(this.c, 2, 2, false, null);
            ll6Var2.setCustomRightImage(R.drawable.msg_invited);
            ll6Var2.setNameColor(brb.w0(null, brb.eh, false));
            int w0 = brb.w0(null, brb.ch, false);
            int w02 = brb.w0(null, brb.gh, false);
            ll6Var2.P = true;
            ll6Var2.I = w0;
            ll6Var2.J = w02;
            ll6Var2.setDividerColor(brb.kh);
            ll6Var = ll6Var2;
        }
        return new e99(ll6Var);
    }
}
