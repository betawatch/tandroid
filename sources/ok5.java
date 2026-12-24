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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ok5 extends ai9 {
    public final Context c;
    public final m6a d;
    public mk5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ pk5 x;

    public ok5(pk5 pk5Var, Context context) {
        this.x = pk5Var;
        this.c = context;
        m6a m6aVar = new m6a(true);
        this.d = m6aVar;
        m6aVar.a = new nk5(this);
    }

    @Override // gi9
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        View view = cj9Var.a;
        return !((view instanceof xq6) && this.x.V1.contains(Long.valueOf(((xq6) view).getUserId()))) && cj9Var.f == 0;
    }

    @Override // gi9
    public final int b() {
        return this.f;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // gi9
    public final void f() {
        this.f = 1;
        m6a m6aVar = this.d;
        int size = m6aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = m6aVar.e.size();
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
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User Z1;
        int size;
        String str;
        boolean z2;
        int size2;
        m6a m6aVar = this.d;
        ArrayList arrayList = m6aVar.e;
        ArrayList arrayList2 = m6aVar.g;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                ec5 ec5Var = (ec5) view;
                if (i == this.s) {
                    ec5Var.setText(wi6.M0(2131752340, null));
                    return;
                } else {
                    if (i == this.w) {
                        ec5Var.setText(wi6.M0(2131749224, null));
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
                pk5 pk5Var = this.x;
                if (z) {
                    Z1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    Z1 = pk7.u1(pk5Var.a).Z1(Long.valueOf(fc7.F1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    Z1 = pk7.u1(pk5Var.a).Z1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = moc.p(Z1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = m6aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = m6aVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int C1 = bm.C1(p, str2);
                                if (C1 != -1) {
                                    int length = str2.length();
                                    if (C1 == 0) {
                                        length++;
                                    } else {
                                        C1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(p0c.v0(null, p0c.Yg, false)), C1, length + C1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = moc.r(Z1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int C12 = bm.C1(r, str);
                            if (C12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(p0c.v0(null, p0c.Yg, false)), C12, str.length() + C12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        xq6 xq6Var = (xq6) view;
                        xq6Var.setTag(Integer.valueOf(i));
                        xq6Var.setCustomImageVisible(pk5Var.V1.contains(Long.valueOf(Z1.id)));
                        xq6Var.c(Z1, spannableStringBuilder, p, false);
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
                xq6 xq6Var2 = (xq6) view;
                xq6Var2.setTag(Integer.valueOf(i));
                xq6Var2.setCustomImageVisible(pk5Var.V1.contains(Long.valueOf(Z1.id)));
                xq6Var2.c(Z1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                pk5 pk5Var2 = this.x;
                if (z) {
                }
                String p2 = moc.p(Z1);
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
                xq6 xq6Var22 = (xq6) view;
                xq6Var22.setTag(Integer.valueOf(i));
                xq6Var22.setCustomImageVisible(pk5Var2.V1.contains(Long.valueOf(Z1.id)));
                xq6Var22.c(Z1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        pk5 pk5Var22 = this.x;
        if (z) {
        }
        String p22 = moc.p(Z1);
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
        xq6 xq6Var222 = (xq6) view;
        xq6Var222.setTag(Integer.valueOf(i));
        xq6Var222.setCustomImageVisible(pk5Var22.V1.contains(Long.valueOf(Z1.id)));
        xq6Var222.c(Z1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, ec5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        xq6 xq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? ec5Var = new ec5(context, null);
                r1c.h(p0c.Sg, null, ec5Var);
                ec5Var.setTextColor(p0c.zh);
                xq6Var = ec5Var;
            } else if (i != 2) {
                xq6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new oi9(-1, bm.M(56.0f)));
                xq6Var = view;
            }
        } else {
            xq6 xq6Var2 = new xq6(2, 2, null, this.c, false);
            xq6Var2.setCustomRightImage(R.drawable.msg_invited);
            xq6Var2.setNameColor(p0c.v0(null, p0c.Wg, false));
            int v0 = p0c.v0(null, p0c.Ug, false);
            int v02 = p0c.v0(null, p0c.Yg, false);
            xq6Var2.P = true;
            xq6Var2.I = v0;
            xq6Var2.J = v02;
            xq6Var2.setDividerColor(p0c.ch);
            xq6Var = xq6Var2;
        }
        return new lh9(xq6Var);
    }
}
