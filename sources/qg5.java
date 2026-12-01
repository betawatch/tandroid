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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qg5 extends tb9 {
    public final Context c;
    public final m0a d;
    public og5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ rg5 x;

    public qg5(rg5 rg5Var, Context context) {
        this.x = rg5Var;
        this.c = context;
        m0a m0aVar = new m0a(true);
        this.d = m0aVar;
        m0aVar.a = new pg5(this);
    }

    @Override // cc9
    public final void A(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        View view = zc9Var.a;
        return !((view instanceof rm6) && this.x.V1.contains(Long.valueOf(((rm6) view).getUserId()))) && zc9Var.f == 0;
    }

    @Override // cc9
    public final int b() {
        return this.f;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // cc9
    public final void f() {
        this.f = 1;
        m0a m0aVar = this.d;
        int size = m0aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = m0aVar.e.size();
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        m0a m0aVar = this.d;
        ArrayList arrayList = m0aVar.e;
        ArrayList arrayList2 = m0aVar.g;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                m85 m85Var = (m85) view;
                if (i == this.s) {
                    m85Var.setText(ue6.M0(2131752341, null));
                    return;
                } else {
                    if (i == this.w) {
                        m85Var.setText(ue6.M0(2131749298, null));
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
                rg5 rg5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = fg7.s1(rg5Var.a).X1(Long.valueOf(z77.B1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = fg7.s1(rg5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = rgc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = m0aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = m0aVar.c;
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
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(etb.w0(null, etb.gh, false)), z1, length + z1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                zd4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = rgc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int z12 = gl.z1(r, str);
                            if (z12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(etb.w0(null, etb.gh, false)), z12, str.length() + z12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        rm6 rm6Var = (rm6) view;
                        rm6Var.setTag(Integer.valueOf(i));
                        rm6Var.setCustomImageVisible(rg5Var.V1.contains(Long.valueOf(X1.id)));
                        rm6Var.c(X1, spannableStringBuilder, p, false);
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
                rm6 rm6Var2 = (rm6) view;
                rm6Var2.setTag(Integer.valueOf(i));
                rm6Var2.setCustomImageVisible(rg5Var.V1.contains(Long.valueOf(X1.id)));
                rm6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                rg5 rg5Var2 = this.x;
                if (z) {
                }
                String p2 = rgc.p(X1);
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
                rm6 rm6Var22 = (rm6) view;
                rm6Var22.setTag(Integer.valueOf(i));
                rm6Var22.setCustomImageVisible(rg5Var2.V1.contains(Long.valueOf(X1.id)));
                rm6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        rg5 rg5Var22 = this.x;
        if (z) {
        }
        String p22 = rgc.p(X1);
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
        rm6 rm6Var222 = (rm6) view;
        rm6Var222.setTag(Integer.valueOf(i));
        rm6Var222.setCustomImageVisible(rg5Var22.V1.contains(Long.valueOf(X1.id)));
        rm6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, m85] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        rm6 rm6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? m85Var = new m85(context, null);
                cub.h(etb.ah, null, m85Var);
                m85Var.setTextColor(etb.Hh);
                rm6Var = m85Var;
            } else if (i != 2) {
                rm6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new lc9(-1, gl.M(56.0f)));
                rm6Var = view;
            }
        } else {
            rm6 rm6Var2 = new rm6(this.c, 2, 2, false, null);
            rm6Var2.setCustomRightImage(R.drawable.msg_invited);
            rm6Var2.setNameColor(etb.w0(null, etb.eh, false));
            int w0 = etb.w0(null, etb.ch, false);
            int w02 = etb.w0(null, etb.gh, false);
            rm6Var2.P = true;
            rm6Var2.I = w0;
            rm6Var2.J = w02;
            rm6Var2.setDividerColor(etb.kh);
            rm6Var = rm6Var2;
        }
        return new eb9(rm6Var);
    }
}
