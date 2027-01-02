// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ln5 extends e {
    public by9 a;
    public int b;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.U6));
        hashSet.add(Integer.valueOf(eve.X5));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.D6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131751055, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 13);
        t1Var.setOrientation(1);
        by9 by9Var = new by9(context, t1Var, this.resourceProvider, false);
        this.a = by9Var;
        by9Var.setFillViewport(true);
        this.a.setVerticalScrollBarEnabled(false);
        fwe.h(eve.U6, this.resourceProvider, this.a);
        this.a.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.a, f2i.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setTag(-33024);
        frameLayout2.setPadding(0, pm.M(8.0f), 0, pm.M(12.0f));
        t1Var.addView(frameLayout2, f2i.o(-1, -2));
        m43 m43Var = new m43(this, context, frameLayout2, (byte) 1);
        m43Var.setScaleType(ImageView.ScaleType.FIT_XY);
        this.a.addOnLayoutChangeListener(new fl1(m43Var, (byte) 5));
        frameLayout2.addView(m43Var, f2i.e(-1, -2, 1));
        TextView textView = new TextView(context);
        fwe.h(eve.X5, this.resourceProvider, textView);
        fwe.X(textView, eve.A6, this.resourceProvider);
        textView.setGravity(17);
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setTextSize(1, 16.0f);
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        textView.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        t1Var.addView(textView, f2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTag(-33024);
        fwe.X(textView2, eve.v6, this.resourceProvider);
        fwe.G(textView2, eve.D6, this.resourceProvider);
        textView2.setTextSize(1, 14.0f);
        textView2.setLinksClickable(true);
        textView2.setClickable(true);
        textView2.setGravity(17);
        textView2.setMovementMethod(new lm((byte) 2));
        textView2.setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), pm.M(12.0f));
        t1Var.addView(textView2, f2i.o(-1, -2));
        eub c1 = rd7.w1(this.currentAccount).c1(Integer.valueOf(this.b));
        if (c1 != null) {
            sd sdVar = new sd((byte) 3);
            m43Var.setImageDrawable(sdVar);
            byte[] bArr = c1.key_hash;
            sdVar.b = bArr;
            if (bArr == null) {
                byte[] bArr2 = new byte[16];
                System.arraycopy(Utilities.n(c1.auth_key), 0, bArr2, 0, 16);
                sdVar.b = bArr2;
                c1.key_hash = bArr2;
            }
            sdVar.invalidateSelf();
            w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(c1.user_id));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            byte[] bArr3 = c1.key_hash;
            if (bArr3.length > 16) {
                String f = Utilities.f(bArr3);
                for (int i = 0; i < 32; i++) {
                    if (i != 0) {
                        if (i % 8 == 0) {
                            spannableStringBuilder.append('\n');
                        } else if (i % 4 == 0) {
                            spannableStringBuilder.append(' ');
                        }
                    }
                    int i2 = i << 1;
                    spannableStringBuilder.append((CharSequence) f.substring(i2, i2 + 2));
                    if (i % 8 != 7) {
                        spannableStringBuilder.append(' ');
                    }
                }
            }
            textView.setText(spannableStringBuilder.toString());
            spannableStringBuilder.clear();
            String str = b2.first_name;
            spannableStringBuilder.append((CharSequence) pm.X2(md6.a0("EncryptionKeyDescription", null, 2131751054, str, str)));
            int indexOf = spannableStringBuilder.toString().indexOf("telegram.org");
            if (indexOf != -1) {
                spannableStringBuilder.setSpan(new fff(md6.M0(2131751053, null), null), indexOf, indexOf + 12, 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final by9 getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.b = getArguments().getInt("chat_id");
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
