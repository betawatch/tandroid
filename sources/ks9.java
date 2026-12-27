// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ks9 extends LinearLayout {
    public static final /* synthetic */ int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(ls9.a(an.X2(oo6.M0(i, null))));
            } else {
                arrayList.add(ls9.a(an.X2(oo6.M0(i2, null))));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [boolean] */
    public void set(TLRPC.RequestPeerType requestPeerType) {
        ArrayList arrayList = this.b;
        if (this.a != requestPeerType) {
            this.a = requestPeerType;
            removeAllViews();
            arrayList.clear();
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131746904, 2131746905);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131746912, 2131746913);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(ls9.a(an.X2(oo6.M0(2131746915, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(ls9.a(an.X2(oo6.M0(2131746914, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131746906, 2131746907);
                    a(requestPeerType.forum, 2131746910, 2131746911);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(ls9.a(an.X2(oo6.M0(2131746909, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(ls9.a(an.X2(oo6.M0(2131746908, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder X2 = an.X2(oo6.M0(2131746902, null));
                    SpannableStringBuilder X22 = an.X2(oo6.M0(2131746903, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            dd9.n(1, z ? oo6.M0(2131751247, null) : oo6.M0(2131751246, null), arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            dd9.n(1, oo6.M0(2131751235, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            dd9.n(1, oo6.M0(2131751242, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            dd9.n(1, oo6.M0(z ? 2131751244 : 2131751239, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            dd9.n(1, oo6.M0(2131751251, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            dd9.n(1, oo6.M0(2131751253, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            dd9.n(1, oo6.M0(2131751236, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            dd9.n(1, oo6.M0(2131751254, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            dd9.n(1, oo6.M0(2131751226, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            dd9.n(1, oo6.M0(2131744354, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            dd9.n(1, oo6.M0(2131748331, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(ls9.a(TextUtils.concat(X22, " ", ((ls9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X2);
                            valueOf.append((CharSequence) " ");
                            for (int i = 0; i < arrayList2.size(); i++) {
                                if (i > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((ls9) arrayList2.get(i)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(ls9.a(valueOf));
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            mr5 mr5Var = new mr5(getContext(), 20);
            mr5Var.setText(oo6.M0(2131746901, null));
            int i2 = fqd.X5;
            hrd.h(i2, null, mr5Var);
            addView(mr5Var, hyg.o(-1, -2));
            View ns4Var = new ns4(getContext(), 9, (byte) 1);
            ns4Var.setBackground(null);
            hrd.h(i2, null, ns4Var);
            addView(ns4Var, hyg.o(-1, -2));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ls9 ls9Var = (ls9) obj;
                Context context = getContext();
                t1 t1Var = new t1((byte) 8, context, false);
                hrd.h(fqd.X5, null, t1Var);
                t1Var.setOrientation(0);
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(ls9Var.a <= 0 ? R.drawable.list_check : R.drawable.list_circle);
                hrd.s(imageView, fqd.F6, null, PorterDuff.Mode.MULTIPLY);
                t1Var.addView(imageView, hyg.q(20, 20, 0.0f, 51, ((ls9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                hrd.X(textView, fqd.t6, null);
                textView.setSingleLine(false);
                textView.setText(ls9Var.b);
                t1Var.addView(textView, hyg.t(-1, -2, 1, 6, 4, 24, 4));
                addView(t1Var, hyg.o(-1, -2));
            }
            int i4 = fqd.X5;
            View ns4Var2 = new ns4(getContext(), 12, (byte) 1);
            ns4Var2.setBackground(null);
            hrd.h(i4, null, ns4Var2);
            addView(ns4Var2, hyg.o(-1, -2));
            Drawable Y0 = fqd.Y0(getContext(), R.drawable.greydivider_bottom, fqd.V6);
            View ns4Var3 = new ns4(getContext(), 12, (byte) 1);
            ns4Var3.setBackground(Y0);
            addView(ns4Var3, hyg.o(-1, -2));
        }
    }
}
