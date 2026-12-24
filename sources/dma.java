// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class dma extends i9 {
    public final /* synthetic */ ema c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dma(ema emaVar, Context context, cb3 cb3Var) {
        super(context, cb3Var, false);
        this.c = emaVar;
    }

    @Override // i9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(or2.f(0.18f, -16777216, -1));
        ema emaVar = this.c;
        mma mmaVar = emaVar.y;
        lma lmaVar = mmaVar.I;
        final byte b2 = 0;
        boolean z = lmaVar != null && lmaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : mmaVar.S.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, xo6.M0(z ? 2131744813 : 2131744814, null), false, mmaVar.s);
        if (!mmaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: cma
            public final /* synthetic */ dma b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                dma dmaVar = this.b;
                switch (b3) {
                    case 0:
                        mma mmaVar2 = dmaVar.c.y;
                        ama amaVar = mmaVar2.S;
                        if (!amaVar.a) {
                            ama amaVar2 = mmaVar2.Q;
                            if (amaVar2 != null) {
                                amaVar.a = true;
                                amaVar2.a = true;
                            } else {
                                amaVar.a = true;
                            }
                            mmaVar2.g(true);
                            mmaVar2.e();
                            mmaVar2.R.a(mmaVar2);
                        }
                        dma dmaVar2 = mmaVar2.f;
                        if (dmaVar2 != null) {
                            dmaVar2.a();
                            break;
                        }
                        break;
                    default:
                        mma mmaVar3 = dmaVar.c.y;
                        ama amaVar3 = mmaVar3.S;
                        if (amaVar3.a) {
                            ama amaVar4 = mmaVar3.Q;
                            if (amaVar4 != null) {
                                amaVar3.a = false;
                                amaVar4.a = false;
                            } else {
                                amaVar3.a = false;
                            }
                            mmaVar3.g(true);
                            mmaVar3.e();
                            mmaVar3.R.a(mmaVar3);
                        }
                        dma dmaVar3 = mmaVar3.f;
                        if (dmaVar3 != null) {
                            dmaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !mmaVar.S.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, xo6.M0(2131744812, null), false, mmaVar.s);
        if (mmaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: cma
            public final /* synthetic */ dma b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                dma dmaVar = this.b;
                switch (b3) {
                    case 0:
                        mma mmaVar2 = dmaVar.c.y;
                        ama amaVar = mmaVar2.S;
                        if (!amaVar.a) {
                            ama amaVar2 = mmaVar2.Q;
                            if (amaVar2 != null) {
                                amaVar.a = true;
                                amaVar2.a = true;
                            } else {
                                amaVar.a = true;
                            }
                            mmaVar2.g(true);
                            mmaVar2.e();
                            mmaVar2.R.a(mmaVar2);
                        }
                        dma dmaVar2 = mmaVar2.f;
                        if (dmaVar2 != null) {
                            dmaVar2.a();
                            break;
                        }
                        break;
                    default:
                        mma mmaVar3 = dmaVar.c.y;
                        ama amaVar3 = mmaVar3.S;
                        if (amaVar3.a) {
                            ama amaVar4 = mmaVar3.Q;
                            if (amaVar4 != null) {
                                amaVar3.a = false;
                                amaVar4.a = false;
                            } else {
                                amaVar3.a = false;
                            }
                            mmaVar3.g(true);
                            mmaVar3.e();
                            mmaVar3.R.a(mmaVar3);
                        }
                        dma dmaVar3 = mmaVar3.f;
                        if (dmaVar3 != null) {
                            dmaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(l8c.B8, mmaVar.s, emaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, mgf.o(-1, 8));
        String M0 = xo6.M0(z ? 2131743949 : 2131743892, null);
        cb3 cb3Var = mmaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        n9c.X(textView, l8c.d5, cb3Var);
        textView.setPadding(cn.M(13.0f), cn.M(8.0f), cn.M(13.0f), cn.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(cn.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, mgf.o(-1, -2));
    }
}
