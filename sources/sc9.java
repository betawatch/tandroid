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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sc9 extends LinearLayout {
    public static final /* synthetic */ int c = 0;
    public erc a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(tc9.a(pm.X2(md6.M0(i, null))));
            } else {
                arrayList.add(tc9.a(pm.X2(md6.M0(i2, null))));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [boolean] */
    public void set(erc ercVar) {
        ArrayList arrayList = this.b;
        if (this.a != ercVar) {
            this.a = ercVar;
            removeAllViews();
            arrayList.clear();
            if (ercVar instanceof irc) {
                a(((irc) ercVar).premium, 2131746871, 2131746872);
            } else {
                boolean z = ercVar instanceof frc;
                if (z) {
                    a(ercVar.has_username, 2131746879, 2131746880);
                    if (ercVar.bot_participant) {
                        arrayList.add(tc9.a(pm.X2(md6.M0(2131746882, null))));
                    }
                    if (ercVar.creator) {
                        arrayList.add(tc9.a(pm.X2(md6.M0(2131746881, null))));
                    }
                } else {
                    a(ercVar.has_username, 2131746873, 2131746874);
                    a(ercVar.forum, 2131746877, 2131746878);
                    if (ercVar.bot_participant) {
                        arrayList.add(tc9.a(pm.X2(md6.M0(2131746876, null))));
                    }
                    if (ercVar.creator) {
                        arrayList.add(tc9.a(pm.X2(md6.M0(2131746875, null))));
                    }
                }
                if (!ercVar.creator) {
                    klb klbVar = ercVar.user_admin_rights;
                    SpannableStringBuilder X2 = pm.X2(md6.M0(2131746869, null));
                    SpannableStringBuilder X22 = pm.X2(md6.M0(2131746870, null));
                    if (klbVar != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (klbVar.change_info) {
                            s98.m(1, z ? md6.M0(2131751247, null) : md6.M0(2131751246, null), arrayList2);
                        }
                        if (klbVar.post_messages && z) {
                            s98.m(1, md6.M0(2131751235, null), arrayList2);
                        }
                        if (klbVar.edit_messages && z) {
                            s98.m(1, md6.M0(2131751242, null), arrayList2);
                        }
                        if (klbVar.delete_messages) {
                            s98.m(1, md6.M0(z ? 2131751244 : 2131751239, null), arrayList2);
                        }
                        if (klbVar.ban_users && !z) {
                            s98.m(1, md6.M0(2131751251, null), arrayList2);
                        }
                        if (klbVar.invite_users) {
                            s98.m(1, md6.M0(2131751253, null), arrayList2);
                        }
                        if (klbVar.pin_messages && !z) {
                            s98.m(1, md6.M0(2131751236, null), arrayList2);
                        }
                        if (klbVar.add_admins) {
                            s98.m(1, md6.M0(2131751254, null), arrayList2);
                        }
                        if (klbVar.anonymous && !z) {
                            s98.m(1, md6.M0(2131751226, null), arrayList2);
                        }
                        if (klbVar.manage_call) {
                            s98.m(1, md6.M0(2131744309, null), arrayList2);
                        }
                        if (klbVar.manage_topics && !z) {
                            s98.m(1, md6.M0(2131748298, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(tc9.a(TextUtils.concat(X22, " ", ((tc9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X2);
                            valueOf.append((CharSequence) " ");
                            for (int i = 0; i < arrayList2.size(); i++) {
                                if (i > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((tc9) arrayList2.get(i)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(tc9.a(valueOf));
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            bh5 bh5Var = new bh5(getContext(), 20);
            bh5Var.setText(md6.M0(2131746868, null));
            int i2 = eve.X5;
            fwe.h(i2, null, bh5Var);
            addView(bh5Var, f2i.o(-1, -2));
            View nk4Var = new nk4(getContext(), 9, (byte) 1);
            nk4Var.setBackground(null);
            fwe.h(i2, null, nk4Var);
            addView(nk4Var, f2i.o(-1, -2));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                tc9 tc9Var = (tc9) obj;
                Context context = getContext();
                t1 t1Var = new t1((byte) 12, context, false);
                fwe.h(eve.X5, null, t1Var);
                t1Var.setOrientation(0);
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(tc9Var.a <= 0 ? R.drawable.list_check : R.drawable.list_circle);
                fwe.s(imageView, eve.F6, null, PorterDuff.Mode.MULTIPLY);
                t1Var.addView(imageView, f2i.q(20, 20, 0.0f, 51, ((tc9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                fwe.X(textView, eve.t6, null);
                textView.setSingleLine(false);
                textView.setText(tc9Var.b);
                t1Var.addView(textView, f2i.t(-1, -2, 1, 6, 4, 24, 4));
                addView(t1Var, f2i.o(-1, -2));
            }
            int i4 = eve.X5;
            View nk4Var2 = new nk4(getContext(), 12, (byte) 1);
            nk4Var2.setBackground(null);
            fwe.h(i4, null, nk4Var2);
            addView(nk4Var2, f2i.o(-1, -2));
            Drawable Y0 = eve.Y0(getContext(), R.drawable.greydivider_bottom, eve.V6);
            View nk4Var3 = new nk4(getContext(), 12, (byte) 1);
            nk4Var3.setBackground(Y0);
            addView(nk4Var3, f2i.o(-1, -2));
        }
    }
}
