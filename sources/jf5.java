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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jf5 extends z79 {
    public final Context c;
    public final jv9 d;
    public if5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ kf5 x;

    public jf5(kf5 kf5Var, Context context) {
        this.x = kf5Var;
        this.c = context;
        jv9 jv9Var = new jv9(true);
        this.d = jv9Var;
        jv9Var.a = new kg4(this);
    }

    @Override // d89
    public final void A(z89 z89Var) {
        View view = z89Var.a;
        if (view instanceof il6) {
            ((il6) view).a();
        }
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        View view = z89Var.a;
        return !((view instanceof il6) && this.x.Y1.contains(Long.valueOf(((il6) view).getUserId()))) && z89Var.f == 0;
    }

    @Override // d89
    public final int b() {
        return this.f;
    }

    @Override // d89
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // d89
    public final void f() {
        this.f = 1;
        jv9 jv9Var = this.d;
        int size = jv9Var.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = jv9Var.e.size();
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
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        TLObject tLObject;
        boolean z;
        w8d b2;
        int size;
        String str;
        boolean z2;
        int size2;
        jv9 jv9Var = this.d;
        ArrayList arrayList = jv9Var.e;
        ArrayList arrayList2 = jv9Var.g;
        int i2 = z89Var.f;
        View view = z89Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                u85 u85Var = (u85) view;
                if (i == this.s) {
                    u85Var.setText(md6.M0(2131752308, null));
                    return;
                } else {
                    if (i == this.w) {
                        u85Var.setText(md6.M0(2131749194, null));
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
                z = tLObject instanceof w8d;
                kf5 kf5Var = this.x;
                if (z) {
                    b2 = (w8d) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    b2 = rd7.w1(kf5Var.a).b2(Long.valueOf(n57.G1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof qnb)) {
                    return;
                } else {
                    b2 = rd7.w1(kf5Var.a).b2(Long.valueOf(((qnb) tLObject).user_id));
                }
                String p = hif.p(b2);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = jv9Var.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = jv9Var.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int C1 = pm.C1(p, str2);
                                if (C1 != -1) {
                                    int length = str2.length();
                                    if (C1 == 0) {
                                        length++;
                                    } else {
                                        C1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(eve.v0(null, eve.Yg, false)), C1, length + C1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = hif.r(b2);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int C12 = pm.C1(r, str);
                            if (C12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(eve.v0(null, eve.Yg, false)), C12, str.length() + C12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        il6 il6Var = (il6) view;
                        il6Var.setTag(Integer.valueOf(i));
                        il6Var.setCustomImageVisible(kf5Var.Y1.contains(Long.valueOf(b2.id)));
                        il6Var.c(b2, spannableStringBuilder, p, false);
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
                il6 il6Var2 = (il6) view;
                il6Var2.setTag(Integer.valueOf(i));
                il6Var2.setCustomImageVisible(kf5Var.Y1.contains(Long.valueOf(b2.id)));
                il6Var2.c(b2, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof w8d;
                kf5 kf5Var2 = this.x;
                if (z) {
                }
                String p2 = hif.p(b2);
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
                il6 il6Var22 = (il6) view;
                il6Var22.setTag(Integer.valueOf(i));
                il6Var22.setCustomImageVisible(kf5Var2.Y1.contains(Long.valueOf(b2.id)));
                il6Var22.c(b2, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof w8d;
        kf5 kf5Var22 = this.x;
        if (z) {
        }
        String p22 = hif.p(b2);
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
        il6 il6Var222 = (il6) view;
        il6Var222.setTag(Integer.valueOf(i));
        il6Var222.setCustomImageVisible(kf5Var22.Y1.contains(Long.valueOf(b2.id)));
        il6Var222.c(b2, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, u85] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        il6 il6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? u85Var = new u85(context, null);
                fwe.h(eve.Sg, null, u85Var);
                u85Var.setTextColor(eve.zh);
                il6Var = u85Var;
            } else if (i != 2) {
                il6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new l89(-1, pm.M(56.0f)));
                il6Var = view;
            }
        } else {
            il6 il6Var2 = new il6(2, 2, null, this.c, false);
            il6Var2.setCustomRightImage(R.drawable.msg_invited);
            il6Var2.setNameColor(eve.v0(null, eve.Wg, false));
            int v0 = eve.v0(null, eve.Ug, false);
            int v02 = eve.v0(null, eve.Yg, false);
            il6Var2.S = true;
            il6Var2.L = v0;
            il6Var2.M = v02;
            il6Var2.setDividerColor(eve.ch);
            il6Var = il6Var2;
        }
        return new k79(il6Var);
    }
}
