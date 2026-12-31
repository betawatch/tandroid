// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class m7a extends i9 {
    public final /* synthetic */ n7a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7a(n7a n7aVar, Context context, j63 j63Var) {
        super(context, j63Var, false);
        this.c = n7aVar;
    }

    @Override // i9
    public final void k(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(en2.f(0.18f, -16777216, -1));
        n7a n7aVar = this.c;
        u7a u7aVar = n7aVar.y;
        t7a t7aVar = u7aVar.I;
        final byte b2 = 0;
        boolean z = t7aVar != null && t7aVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : u7aVar.S.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, rf6.M0(z ? 2131744781 : 2131744782, null), false, u7aVar.s);
        if (!u7aVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: l7a
            public final /* synthetic */ m7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                m7a m7aVar = this.b;
                switch (b3) {
                    case 0:
                        u7a u7aVar2 = m7aVar.c.y;
                        j7a j7aVar = u7aVar2.S;
                        if (!j7aVar.a) {
                            j7a j7aVar2 = u7aVar2.Q;
                            if (j7aVar2 != null) {
                                j7aVar.a = true;
                                j7aVar2.a = true;
                            } else {
                                j7aVar.a = true;
                            }
                            u7aVar2.g(true);
                            u7aVar2.e();
                            u7aVar2.R.a(u7aVar2);
                        }
                        m7a m7aVar2 = u7aVar2.f;
                        if (m7aVar2 != null) {
                            m7aVar2.a();
                            break;
                        }
                        break;
                    default:
                        u7a u7aVar3 = m7aVar.c.y;
                        j7a j7aVar3 = u7aVar3.S;
                        if (j7aVar3.a) {
                            j7a j7aVar4 = u7aVar3.Q;
                            if (j7aVar4 != null) {
                                j7aVar3.a = false;
                                j7aVar4.a = false;
                            } else {
                                j7aVar3.a = false;
                            }
                            u7aVar3.g(true);
                            u7aVar3.e();
                            u7aVar3.R.a(u7aVar3);
                        }
                        m7a m7aVar3 = u7aVar3.f;
                        if (m7aVar3 != null) {
                            m7aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !u7aVar.S.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, rf6.M0(2131744780, null), false, u7aVar.s);
        if (u7aVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: l7a
            public final /* synthetic */ m7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                m7a m7aVar = this.b;
                switch (b3) {
                    case 0:
                        u7a u7aVar2 = m7aVar.c.y;
                        j7a j7aVar = u7aVar2.S;
                        if (!j7aVar.a) {
                            j7a j7aVar2 = u7aVar2.Q;
                            if (j7aVar2 != null) {
                                j7aVar.a = true;
                                j7aVar2.a = true;
                            } else {
                                j7aVar.a = true;
                            }
                            u7aVar2.g(true);
                            u7aVar2.e();
                            u7aVar2.R.a(u7aVar2);
                        }
                        m7a m7aVar2 = u7aVar2.f;
                        if (m7aVar2 != null) {
                            m7aVar2.a();
                            break;
                        }
                        break;
                    default:
                        u7a u7aVar3 = m7aVar.c.y;
                        j7a j7aVar3 = u7aVar3.S;
                        if (j7aVar3.a) {
                            j7a j7aVar4 = u7aVar3.Q;
                            if (j7aVar4 != null) {
                                j7aVar3.a = false;
                                j7aVar4.a = false;
                            } else {
                                j7aVar3.a = false;
                            }
                            u7aVar3.g(true);
                            u7aVar3.e();
                            u7aVar3.R.a(u7aVar3);
                        }
                        m7a m7aVar3 = u7aVar3.f;
                        if (m7aVar3 != null) {
                            m7aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(ave.B8, u7aVar.s, n7aVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, g2i.o(-1, 8));
        String M0 = rf6.M0(z ? 2131743916 : 2131743859, null);
        j63 j63Var = u7aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        bwe.X(textView, ave.d5, j63Var);
        textView.setPadding(pm.M(13.0f), pm.M(8.0f), pm.M(13.0f), pm.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(pm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, g2i.o(-1, -2));
    }
}
