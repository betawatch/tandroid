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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rp5 extends on9 {
    public final Context c;
    public final pca d;
    public pp5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ sp5 x;

    public rp5(sp5 sp5Var, Context context) {
        this.x = sp5Var;
        this.c = context;
        pca pcaVar = new pca(true);
        this.d = pcaVar;
        pcaVar.a = new qp5(this);
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof qw6) {
            ((qw6) view).a();
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        View view = qo9Var.a;
        return !((view instanceof qw6) && this.x.Y1.contains(Long.valueOf(((qw6) view).getUserId()))) && qo9Var.f == 0;
    }

    @Override // un9
    public final int b() {
        return this.f;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // un9
    public final void f() {
        this.f = 1;
        pca pcaVar = this.d;
        int size = pcaVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = pcaVar.e.size();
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User b2;
        int size;
        String str;
        boolean z2;
        int size2;
        pca pcaVar = this.d;
        ArrayList arrayList = pcaVar.e;
        ArrayList arrayList2 = pcaVar.g;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                kh5 kh5Var = (kh5) view;
                if (i == this.s) {
                    kh5Var.setText(oo6.M0(2131752308, null));
                    return;
                } else {
                    if (i == this.w) {
                        kh5Var.setText(oo6.M0(2131749194, null));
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
                sp5 sp5Var = this.x;
                if (z) {
                    b2 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    b2 = wp7.w1(sp5Var.a).b2(Long.valueOf(hh7.F1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    b2 = wp7.w1(sp5Var.a).b2(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = nee.p(b2);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = pcaVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = pcaVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int C1 = an.C1(p, str2);
                                if (C1 != -1) {
                                    int length = str2.length();
                                    if (C1 == 0) {
                                        length++;
                                    } else {
                                        C1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(fqd.v0(null, fqd.Yg, false)), C1, length + C1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                lk4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = nee.r(b2);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int C12 = an.C1(r, str);
                            if (C12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(fqd.v0(null, fqd.Yg, false)), C12, str.length() + C12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        qw6 qw6Var = (qw6) view;
                        qw6Var.setTag(Integer.valueOf(i));
                        qw6Var.setCustomImageVisible(sp5Var.Y1.contains(Long.valueOf(b2.id)));
                        qw6Var.c(b2, spannableStringBuilder, p, false);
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
                qw6 qw6Var2 = (qw6) view;
                qw6Var2.setTag(Integer.valueOf(i));
                qw6Var2.setCustomImageVisible(sp5Var.Y1.contains(Long.valueOf(b2.id)));
                qw6Var2.c(b2, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                sp5 sp5Var2 = this.x;
                if (z) {
                }
                String p2 = nee.p(b2);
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
                qw6 qw6Var22 = (qw6) view;
                qw6Var22.setTag(Integer.valueOf(i));
                qw6Var22.setCustomImageVisible(sp5Var2.Y1.contains(Long.valueOf(b2.id)));
                qw6Var22.c(b2, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        sp5 sp5Var22 = this.x;
        if (z) {
        }
        String p22 = nee.p(b2);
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
        qw6 qw6Var222 = (qw6) view;
        qw6Var222.setTag(Integer.valueOf(i));
        qw6Var222.setCustomImageVisible(sp5Var22.Y1.contains(Long.valueOf(b2.id)));
        qw6Var222.c(b2, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, kh5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        qw6 qw6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? kh5Var = new kh5(context, null);
                hrd.h(fqd.Sg, null, kh5Var);
                kh5Var.setTextColor(fqd.zh);
                qw6Var = kh5Var;
            } else if (i != 2) {
                qw6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new co9(-1, an.M(56.0f)));
                qw6Var = view;
            }
        } else {
            qw6 qw6Var2 = new qw6(2, 2, null, this.c, false);
            qw6Var2.setCustomRightImage(R.drawable.msg_invited);
            qw6Var2.setNameColor(fqd.v0(null, fqd.Wg, false));
            int v0 = fqd.v0(null, fqd.Ug, false);
            int v02 = fqd.v0(null, fqd.Yg, false);
            qw6Var2.S = true;
            qw6Var2.L = v0;
            qw6Var2.M = v02;
            qw6Var2.setDividerColor(fqd.ch);
            qw6Var = qw6Var2;
        }
        return new zm9(qw6Var);
    }
}
