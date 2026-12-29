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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hk5 extends bh9 {
    public final Context c;
    public final q5a d;
    public gk5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ ik5 x;

    public hk5(ik5 ik5Var, Context context) {
        this.x = ik5Var;
        this.c = context;
        q5a q5aVar = new q5a(true);
        this.d = q5aVar;
        q5aVar.a = new nk4(this);
    }

    @Override // gh9
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof fr6) {
            ((fr6) view).a();
        }
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        View view = ci9Var.a;
        return !((view instanceof fr6) && this.x.Y1.contains(Long.valueOf(((fr6) view).getUserId()))) && ci9Var.f == 0;
    }

    @Override // gh9
    public final int b() {
        return this.f;
    }

    @Override // gh9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // gh9
    public final void f() {
        this.f = 1;
        q5a q5aVar = this.d;
        int size = q5aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = q5aVar.e.size();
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
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        TLObject tLObject;
        boolean z;
        k2d b2;
        int size;
        String str;
        boolean z2;
        int size2;
        q5a q5aVar = this.d;
        ArrayList arrayList = q5aVar.e;
        ArrayList arrayList2 = q5aVar.g;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                kd5 kd5Var = (kd5) view;
                if (i == this.s) {
                    kd5Var.setText(fj6.M0(2131752308, null));
                    return;
                } else {
                    if (i == this.w) {
                        kd5Var.setText(fj6.M0(2131749194, null));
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
                z = tLObject instanceof k2d;
                ik5 ik5Var = this.x;
                if (z) {
                    b2 = (k2d) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    b2 = mk7.w1(ik5Var.a).b2(Long.valueOf(dc7.G1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    b2 = mk7.w1(ik5Var.a).b2(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = faf.p(b2);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = q5aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = q5aVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int C1 = nm.C1(p, str2);
                                if (C1 != -1) {
                                    int length = str2.length();
                                    if (C1 == 0) {
                                        length++;
                                    } else {
                                        C1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(yle.v0(null, yle.Yg, false)), C1, length + C1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = faf.r(b2);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int C12 = nm.C1(r, str);
                            if (C12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(yle.v0(null, yle.Yg, false)), C12, str.length() + C12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        fr6 fr6Var = (fr6) view;
                        fr6Var.setTag(Integer.valueOf(i));
                        fr6Var.setCustomImageVisible(ik5Var.Y1.contains(Long.valueOf(b2.id)));
                        fr6Var.c(b2, spannableStringBuilder, p, false);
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
                fr6 fr6Var2 = (fr6) view;
                fr6Var2.setTag(Integer.valueOf(i));
                fr6Var2.setCustomImageVisible(ik5Var.Y1.contains(Long.valueOf(b2.id)));
                fr6Var2.c(b2, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof k2d;
                ik5 ik5Var2 = this.x;
                if (z) {
                }
                String p2 = faf.p(b2);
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
                fr6 fr6Var22 = (fr6) view;
                fr6Var22.setTag(Integer.valueOf(i));
                fr6Var22.setCustomImageVisible(ik5Var2.Y1.contains(Long.valueOf(b2.id)));
                fr6Var22.c(b2, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof k2d;
        ik5 ik5Var22 = this.x;
        if (z) {
        }
        String p22 = faf.p(b2);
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
        fr6 fr6Var222 = (fr6) view;
        fr6Var222.setTag(Integer.valueOf(i));
        fr6Var222.setCustomImageVisible(ik5Var22.Y1.contains(Long.valueOf(b2.id)));
        fr6Var222.c(b2, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, kd5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        fr6 fr6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? kd5Var = new kd5(context, null);
                ane.h(yle.Sg, null, kd5Var);
                kd5Var.setTextColor(yle.zh);
                fr6Var = kd5Var;
            } else if (i != 2) {
                fr6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new oh9(-1, nm.M(56.0f)));
                fr6Var = view;
            }
        } else {
            fr6 fr6Var2 = new fr6(2, 2, null, this.c, false);
            fr6Var2.setCustomRightImage(R.drawable.msg_invited);
            fr6Var2.setNameColor(yle.v0(null, yle.Wg, false));
            int v0 = yle.v0(null, yle.Ug, false);
            int v02 = yle.v0(null, yle.Yg, false);
            fr6Var2.S = true;
            fr6Var2.L = v0;
            fr6Var2.M = v02;
            fr6Var2.setDividerColor(yle.ch);
            fr6Var = fr6Var2;
        }
        return new mg9(fr6Var);
    }
}
