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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tf5 extends qa9 {
    public final Context c;
    public final jz9 d;
    public rf5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ uf5 x;

    public tf5(uf5 uf5Var, Context context) {
        this.x = uf5Var;
        this.c = context;
        jz9 jz9Var = new jz9(true);
        this.d = jz9Var;
        jz9Var.a = new sf5(this);
    }

    @Override // xa9
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        View view = ub9Var.a;
        return !((view instanceof ul6) && this.x.Z1.contains(Long.valueOf(((ul6) view).getUserId()))) && ub9Var.f == 0;
    }

    @Override // xa9
    public final int b() {
        return this.f;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // xa9
    public final void f() {
        this.f = 1;
        jz9 jz9Var = this.d;
        int size = jz9Var.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = jz9Var.e.size();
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
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        jz9 jz9Var = this.d;
        ArrayList arrayList = jz9Var.e;
        ArrayList arrayList2 = jz9Var.g;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                p75 p75Var = (p75) view;
                if (i == this.s) {
                    p75Var.setText(xd6.M0(2131752341, null));
                    return;
                } else {
                    if (i == this.w) {
                        p75Var.setText(xd6.M0(2131749298, null));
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
                uf5 uf5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = ef7.s1(uf5Var.a).X1(Long.valueOf(a77.B1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = ef7.s1(uf5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = jfc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = jz9Var.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = jz9Var.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int z1 = hl.z1(p, str2);
                                if (z1 != -1) {
                                    int length = str2.length();
                                    if (z1 == 0) {
                                        length++;
                                    } else {
                                        z1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(xrb.w0(null, xrb.gh, false)), z1, length + z1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                ed4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = jfc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int z12 = hl.z1(r, str);
                            if (z12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(xrb.w0(null, xrb.gh, false)), z12, str.length() + z12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        ul6 ul6Var = (ul6) view;
                        ul6Var.setTag(Integer.valueOf(i));
                        ul6Var.setCustomImageVisible(uf5Var.Z1.contains(Long.valueOf(X1.id)));
                        ul6Var.c(X1, spannableStringBuilder, p, false);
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
                ul6 ul6Var2 = (ul6) view;
                ul6Var2.setTag(Integer.valueOf(i));
                ul6Var2.setCustomImageVisible(uf5Var.Z1.contains(Long.valueOf(X1.id)));
                ul6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                uf5 uf5Var2 = this.x;
                if (z) {
                }
                String p2 = jfc.p(X1);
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
                ul6 ul6Var22 = (ul6) view;
                ul6Var22.setTag(Integer.valueOf(i));
                ul6Var22.setCustomImageVisible(uf5Var2.Z1.contains(Long.valueOf(X1.id)));
                ul6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        uf5 uf5Var22 = this.x;
        if (z) {
        }
        String p22 = jfc.p(X1);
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
        ul6 ul6Var222 = (ul6) view;
        ul6Var222.setTag(Integer.valueOf(i));
        ul6Var222.setCustomImageVisible(uf5Var22.Z1.contains(Long.valueOf(X1.id)));
        ul6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, p75] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        ul6 ul6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? p75Var = new p75(context, null);
                vsb.h(xrb.ah, null, p75Var);
                p75Var.setTextColor(xrb.Hh);
                ul6Var = p75Var;
            } else if (i != 2) {
                ul6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new gb9(-1, hl.M(56.0f)));
                ul6Var = view;
            }
        } else {
            ul6 ul6Var2 = new ul6(this.c, 2, 2, false, null);
            ul6Var2.setCustomRightImage(R.drawable.msg_invited);
            ul6Var2.setNameColor(xrb.w0(null, xrb.eh, false));
            int w0 = xrb.w0(null, xrb.ch, false);
            int w02 = xrb.w0(null, xrb.gh, false);
            ul6Var2.P = true;
            ul6Var2.I = w0;
            ul6Var2.J = w02;
            ul6Var2.setDividerColor(xrb.kh);
            ul6Var = ul6Var2;
        }
        return new ba9(ul6Var);
    }
}
