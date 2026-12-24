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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cq5 extends to9 {
    public final Context c;
    public final wda d;
    public aq5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ dq5 x;

    public cq5(dq5 dq5Var, Context context) {
        this.x = dq5Var;
        this.c = context;
        wda wdaVar = new wda(true);
        this.d = wdaVar;
        wdaVar.a = new bq5(this);
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        View view = vp9Var.a;
        return !((view instanceof yw6) && this.x.Y1.contains(Long.valueOf(((yw6) view).getUserId()))) && vp9Var.f == 0;
    }

    @Override // zo9
    public final int b() {
        return this.f;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // zo9
    public final void f() {
        this.f = 1;
        wda wdaVar = this.d;
        int size = wdaVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = wdaVar.e.size();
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User a2;
        int size;
        String str;
        boolean z2;
        int size2;
        wda wdaVar = this.d;
        ArrayList arrayList = wdaVar.e;
        ArrayList arrayList2 = wdaVar.g;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                vh5 vh5Var = (vh5) view;
                if (i == this.s) {
                    vh5Var.setText(xo6.M0(2131752308, null));
                    return;
                } else {
                    if (i == this.w) {
                        vh5Var.setText(xo6.M0(2131749191, null));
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
                dq5 dq5Var = this.x;
                if (z) {
                    a2 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    a2 = pq7.v1(dq5Var.a).a2(Long.valueOf(fi7.F1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    a2 = pq7.v1(dq5Var.a).a2(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = uwc.p(a2);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = wdaVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = wdaVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int C1 = cn.C1(p, str2);
                                if (C1 != -1) {
                                    int length = str2.length();
                                    if (C1 == 0) {
                                        length++;
                                    } else {
                                        C1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(l8c.v0(null, l8c.Yg, false)), C1, length + C1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                tk4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = uwc.r(a2);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int C12 = cn.C1(r, str);
                            if (C12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(l8c.v0(null, l8c.Yg, false)), C12, str.length() + C12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        yw6 yw6Var = (yw6) view;
                        yw6Var.setTag(Integer.valueOf(i));
                        yw6Var.setCustomImageVisible(dq5Var.Y1.contains(Long.valueOf(a2.id)));
                        yw6Var.c(a2, spannableStringBuilder, p, false);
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
                yw6 yw6Var2 = (yw6) view;
                yw6Var2.setTag(Integer.valueOf(i));
                yw6Var2.setCustomImageVisible(dq5Var.Y1.contains(Long.valueOf(a2.id)));
                yw6Var2.c(a2, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                dq5 dq5Var2 = this.x;
                if (z) {
                }
                String p2 = uwc.p(a2);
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
                yw6 yw6Var22 = (yw6) view;
                yw6Var22.setTag(Integer.valueOf(i));
                yw6Var22.setCustomImageVisible(dq5Var2.Y1.contains(Long.valueOf(a2.id)));
                yw6Var22.c(a2, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        dq5 dq5Var22 = this.x;
        if (z) {
        }
        String p22 = uwc.p(a2);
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
        yw6 yw6Var222 = (yw6) view;
        yw6Var222.setTag(Integer.valueOf(i));
        yw6Var222.setCustomImageVisible(dq5Var22.Y1.contains(Long.valueOf(a2.id)));
        yw6Var222.c(a2, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, vh5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        yw6 yw6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? vh5Var = new vh5(context, null);
                n9c.h(l8c.Sg, null, vh5Var);
                vh5Var.setTextColor(l8c.zh);
                yw6Var = vh5Var;
            } else if (i != 2) {
                yw6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new hp9(-1, cn.M(56.0f)));
                yw6Var = view;
            }
        } else {
            yw6 yw6Var2 = new yw6(2, 2, null, this.c, false);
            yw6Var2.setCustomRightImage(R.drawable.msg_invited);
            yw6Var2.setNameColor(l8c.v0(null, l8c.Wg, false));
            int v0 = l8c.v0(null, l8c.Ug, false);
            int v02 = l8c.v0(null, l8c.Yg, false);
            yw6Var2.S = true;
            yw6Var2.L = v0;
            yw6Var2.M = v02;
            yw6Var2.setDividerColor(l8c.ch);
            yw6Var = yw6Var2;
        }
        return new eo9(yw6Var);
    }
}
