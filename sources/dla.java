// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class dla extends i9 {
    public final /* synthetic */ ela c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dla(ela elaVar, Context context, ab3 ab3Var) {
        super(context, ab3Var, false);
        this.c = elaVar;
    }

    @Override // i9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(mr2.f(0.18f, -16777216, -1));
        ela elaVar = this.c;
        mla mlaVar = elaVar.y;
        lla llaVar = mlaVar.I;
        final byte b2 = 0;
        boolean z = llaVar != null && llaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : mlaVar.S.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, uo6.M0(z ? 2131744816 : 2131744817, null), false, mlaVar.s);
        if (!mlaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: cla
            public final /* synthetic */ dla b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                dla dlaVar = this.b;
                switch (b3) {
                    case 0:
                        mla mlaVar2 = dlaVar.c.y;
                        ala alaVar = mlaVar2.S;
                        if (!alaVar.a) {
                            ala alaVar2 = mlaVar2.Q;
                            if (alaVar2 != null) {
                                alaVar.a = true;
                                alaVar2.a = true;
                            } else {
                                alaVar.a = true;
                            }
                            mlaVar2.g(true);
                            mlaVar2.e();
                            mlaVar2.R.a(mlaVar2);
                        }
                        dla dlaVar2 = mlaVar2.f;
                        if (dlaVar2 != null) {
                            dlaVar2.a();
                            break;
                        }
                        break;
                    default:
                        mla mlaVar3 = dlaVar.c.y;
                        ala alaVar3 = mlaVar3.S;
                        if (alaVar3.a) {
                            ala alaVar4 = mlaVar3.Q;
                            if (alaVar4 != null) {
                                alaVar3.a = false;
                                alaVar4.a = false;
                            } else {
                                alaVar3.a = false;
                            }
                            mlaVar3.g(true);
                            mlaVar3.e();
                            mlaVar3.R.a(mlaVar3);
                        }
                        dla dlaVar3 = mlaVar3.f;
                        if (dlaVar3 != null) {
                            dlaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !mlaVar.S.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, uo6.M0(2131744815, null), false, mlaVar.s);
        if (mlaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: cla
            public final /* synthetic */ dla b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                dla dlaVar = this.b;
                switch (b3) {
                    case 0:
                        mla mlaVar2 = dlaVar.c.y;
                        ala alaVar = mlaVar2.S;
                        if (!alaVar.a) {
                            ala alaVar2 = mlaVar2.Q;
                            if (alaVar2 != null) {
                                alaVar.a = true;
                                alaVar2.a = true;
                            } else {
                                alaVar.a = true;
                            }
                            mlaVar2.g(true);
                            mlaVar2.e();
                            mlaVar2.R.a(mlaVar2);
                        }
                        dla dlaVar2 = mlaVar2.f;
                        if (dlaVar2 != null) {
                            dlaVar2.a();
                            break;
                        }
                        break;
                    default:
                        mla mlaVar3 = dlaVar.c.y;
                        ala alaVar3 = mlaVar3.S;
                        if (alaVar3.a) {
                            ala alaVar4 = mlaVar3.Q;
                            if (alaVar4 != null) {
                                alaVar3.a = false;
                                alaVar4.a = false;
                            } else {
                                alaVar3.a = false;
                            }
                            mlaVar3.g(true);
                            mlaVar3.e();
                            mlaVar3.R.a(mlaVar3);
                        }
                        dla dlaVar3 = mlaVar3.f;
                        if (dlaVar3 != null) {
                            dlaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(d7c.B8, mlaVar.s, elaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, eff.o(-1, 8));
        String M0 = uo6.M0(z ? 2131743952 : 2131743895, null);
        ab3 ab3Var = mlaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        f8c.X(textView, d7c.d5, ab3Var);
        textView.setPadding(cn.M(13.0f), cn.M(8.0f), cn.M(13.0f), cn.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(cn.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, eff.o(-1, -2));
    }
}
