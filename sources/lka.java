// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class lka extends i9 {
    public final /* synthetic */ mka c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lka(mka mkaVar, Context context, y93 y93Var) {
        super(context, y93Var, false);
        this.c = mkaVar;
    }

    @Override // i9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(lq2.f(0.18f, -16777216, -1));
        mka mkaVar = this.c;
        uka ukaVar = mkaVar.y;
        tka tkaVar = ukaVar.I;
        final byte b2 = 0;
        boolean z = tkaVar != null && tkaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : ukaVar.S.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, on6.M0(z ? 2131744887 : 2131744888, null), false, ukaVar.s);
        if (!ukaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: kka
            public final /* synthetic */ lka b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                lka lkaVar = this.b;
                switch (b3) {
                    case 0:
                        uka ukaVar2 = lkaVar.c.y;
                        ika ikaVar = ukaVar2.S;
                        if (!ikaVar.a) {
                            ika ikaVar2 = ukaVar2.Q;
                            if (ikaVar2 != null) {
                                ikaVar.a = true;
                                ikaVar2.a = true;
                            } else {
                                ikaVar.a = true;
                            }
                            ukaVar2.g(true);
                            ukaVar2.e();
                            ukaVar2.R.a(ukaVar2);
                        }
                        lka lkaVar2 = ukaVar2.f;
                        if (lkaVar2 != null) {
                            lkaVar2.a();
                            break;
                        }
                        break;
                    default:
                        uka ukaVar3 = lkaVar.c.y;
                        ika ikaVar3 = ukaVar3.S;
                        if (ikaVar3.a) {
                            ika ikaVar4 = ukaVar3.Q;
                            if (ikaVar4 != null) {
                                ikaVar3.a = false;
                                ikaVar4.a = false;
                            } else {
                                ikaVar3.a = false;
                            }
                            ukaVar3.g(true);
                            ukaVar3.e();
                            ukaVar3.R.a(ukaVar3);
                        }
                        lka lkaVar3 = ukaVar3.f;
                        if (lkaVar3 != null) {
                            lkaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !ukaVar.S.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, on6.M0(2131744886, null), false, ukaVar.s);
        if (ukaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: kka
            public final /* synthetic */ lka b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                lka lkaVar = this.b;
                switch (b3) {
                    case 0:
                        uka ukaVar2 = lkaVar.c.y;
                        ika ikaVar = ukaVar2.S;
                        if (!ikaVar.a) {
                            ika ikaVar2 = ukaVar2.Q;
                            if (ikaVar2 != null) {
                                ikaVar.a = true;
                                ikaVar2.a = true;
                            } else {
                                ikaVar.a = true;
                            }
                            ukaVar2.g(true);
                            ukaVar2.e();
                            ukaVar2.R.a(ukaVar2);
                        }
                        lka lkaVar2 = ukaVar2.f;
                        if (lkaVar2 != null) {
                            lkaVar2.a();
                            break;
                        }
                        break;
                    default:
                        uka ukaVar3 = lkaVar.c.y;
                        ika ikaVar3 = ukaVar3.S;
                        if (ikaVar3.a) {
                            ika ikaVar4 = ukaVar3.Q;
                            if (ikaVar4 != null) {
                                ikaVar3.a = false;
                                ikaVar4.a = false;
                            } else {
                                ikaVar3.a = false;
                            }
                            ukaVar3.g(true);
                            ukaVar3.e();
                            ukaVar3.R.a(ukaVar3);
                        }
                        lka lkaVar3 = ukaVar3.f;
                        if (lkaVar3 != null) {
                            lkaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(j6c.B8, ukaVar.s, mkaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, zdf.o(-1, 8));
        String M0 = on6.M0(z ? 2131744023 : 2131743966, null);
        y93 y93Var = ukaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        m7c.X(textView, j6c.d5, y93Var);
        textView.setPadding(cm.M(13.0f), cm.M(8.0f), cm.M(13.0f), cm.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(cm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, zdf.o(-1, -2));
    }
}
