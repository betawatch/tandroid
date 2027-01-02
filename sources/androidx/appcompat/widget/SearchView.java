package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class SearchView extends c66 implements xk2 {
    public static final wh7 A0;
    public final SearchAutoComplete J;
    public final View K;
    public final View L;
    public final View M;
    public final ImageView N;
    public final ImageView O;
    public final ImageView P;
    public final ImageView Q;
    public final View R;
    public mw9 S;
    public final Rect T;
    public final Rect U;
    public final int[] V;
    public final int[] W;
    public final ImageView a0;
    public final Drawable b0;
    public final int c0;
    public final int d0;
    public final Intent e0;
    public final Intent f0;
    public final CharSequence g0;
    public View.OnFocusChangeListener h0;
    public View.OnClickListener i0;
    public boolean j0;
    public boolean k0;
    public b43 l0;
    public boolean m0;
    public CharSequence n0;
    public boolean o0;
    public boolean p0;
    public int q0;
    public boolean r0;
    public CharSequence s0;
    public boolean t0;
    public int u0;
    public SearchableInfo v0;
    public Bundle w0;
    public final hw9 x0;
    public final hw9 y0;
    public final WeakHashMap z0;

    static {
        wh7 wh7Var = null;
        if (Build.VERSION.SDK_INT < 29) {
            wh7 wh7Var2 = new wh7();
            wh7Var2.a = null;
            wh7Var2.b = null;
            wh7Var2.c = null;
            wh7.a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                wh7Var2.a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                wh7Var2.b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                wh7Var2.c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            wh7Var = wh7Var2;
        }
        A0 = wh7Var;
    }

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.T = new Rect();
        this.U = new Rect();
        this.V = new int[2];
        this.W = new int[2];
        this.x0 = new hw9(this, (byte) 0);
        byte b = 1;
        this.y0 = new hw9(this, b);
        this.z0 = new WeakHashMap();
        a aVar = new a(this);
        b bVar = new b(this);
        jx1 jx1Var = new jx1(this, (byte) 3);
        or orVar = new or(this, b);
        v86 v86Var = new v86(this, (byte) 1);
        jx4 jx4Var = new jx4(this, (byte) 23);
        int[] iArr = i39.u;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        lu6 lu6Var = new lu6(context, obtainStyledAttributes);
        eqf.k(this, context, iArr, attributeSet, obtainStyledAttributes, i);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.J = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.K = findViewById(R.id.search_edit_frame);
        View findViewById = findViewById(R.id.search_plate);
        this.L = findViewById;
        View findViewById2 = findViewById(R.id.submit_area);
        this.M = findViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.N = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.O = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.P = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.Q = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.a0 = imageView5;
        findViewById.setBackground(lu6Var.D0(10));
        findViewById2.setBackground(lu6Var.D0(14));
        imageView.setImageDrawable(lu6Var.D0(13));
        imageView2.setImageDrawable(lu6Var.D0(7));
        imageView3.setImageDrawable(lu6Var.D0(4));
        imageView4.setImageDrawable(lu6Var.D0(16));
        imageView5.setImageDrawable(lu6Var.D0(13));
        this.b0 = lu6Var.D0(12);
        jei.a(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.c0 = obtainStyledAttributes.getResourceId(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.d0 = obtainStyledAttributes.getResourceId(5, 0);
        imageView.setOnClickListener(aVar);
        imageView3.setOnClickListener(aVar);
        imageView2.setOnClickListener(aVar);
        imageView4.setOnClickListener(aVar);
        searchAutoComplete.setOnClickListener(aVar);
        searchAutoComplete.addTextChangedListener(jx4Var);
        searchAutoComplete.setOnEditorActionListener(jx1Var);
        searchAutoComplete.setOnItemClickListener(orVar);
        searchAutoComplete.setOnItemSelectedListener(v86Var);
        searchAutoComplete.setOnKeyListener(bVar);
        searchAutoComplete.setOnFocusChangeListener(new du3(this, (byte) 3));
        setIconifiedByDefault(obtainStyledAttributes.getBoolean(8, true));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.g0 = obtainStyledAttributes.getText(6);
        this.n0 = obtainStyledAttributes.getText(11);
        int i2 = obtainStyledAttributes.getInt(3, -1);
        if (i2 != -1) {
            setImeOptions(i2);
        }
        int i3 = obtainStyledAttributes.getInt(2, -1);
        if (i3 != -1) {
            setInputType(i3);
        }
        setFocusable(obtainStyledAttributes.getBoolean(0, true));
        lu6Var.O0();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.e0 = intent;
        intent.addFlags(TLObject.FLAG_28);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f0 = intent2;
        intent2.addFlags(TLObject.FLAG_28);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.R = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new kx0(this, (byte) 2));
        }
        v(this.j0);
        s();
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.J;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.p0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.J;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.p0 = false;
    }

    public int getImeOptions() {
        return this.J.getImeOptions();
    }

    public int getInputType() {
        return this.J.getInputType();
    }

    public int getMaxWidth() {
        return this.q0;
    }

    public CharSequence getQuery() {
        return this.J.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.n0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.v0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.g0 : getContext().getText(this.v0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.d0;
    }

    public int getSuggestionRowLayout() {
        return this.c0;
    }

    public b43 getSuggestionsAdapter() {
        return this.l0;
    }

    public final Intent i(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(TLObject.FLAG_28);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.s0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.w0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.v0.getSearchActivity());
        return intent;
    }

    public final Intent j(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.w0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void k() {
        int i = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.J;
        if (i >= 29) {
            c.a(searchAutoComplete);
            return;
        }
        wh7 wh7Var = A0;
        wh7Var.getClass();
        wh7.a();
        Method method = wh7Var.a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        wh7Var.getClass();
        wh7.a();
        Method method2 = wh7Var.b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    public final void l() {
        SearchAutoComplete searchAutoComplete = this.J;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.j0) {
            clearFocus();
            v(true);
        }
    }

    public final void m(int i) {
        int i2;
        String g;
        Cursor cursor = this.l0.c;
        if (cursor != null && cursor.moveToPosition(i)) {
            Intent intent = null;
            try {
                int i3 = zcb.R;
                String g2 = zcb.g(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (g2 == null) {
                    g2 = this.v0.getSuggestIntentAction();
                }
                if (g2 == null) {
                    g2 = "android.intent.action.SEARCH";
                }
                String g3 = zcb.g(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (g3 == null) {
                    g3 = this.v0.getSuggestIntentData();
                }
                if (g3 != null && (g = zcb.g(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    g3 = g3 + "/" + Uri.encode(g);
                }
                intent = i(g2, g3 == null ? null : Uri.parse(g3), zcb.g(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), zcb.g(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e) {
                try {
                    i2 = cursor.getPosition();
                } catch (RuntimeException unused) {
                    i2 = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + i2 + " returned exception.", e);
            }
            if (intent != null) {
                try {
                    getContext().startActivity(intent);
                } catch (RuntimeException e2) {
                    Log.e("SearchView", "Failed launch activity: " + intent, e2);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.J;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void n(int i) {
        Editable text = this.J.getText();
        Cursor cursor = this.l0.c;
        if (cursor != null) {
            if (!cursor.moveToPosition(i)) {
                setQuery(text);
                return;
            }
            String c = this.l0.c(cursor);
            if (c != null) {
                setQuery(c);
            } else {
                setQuery(text);
            }
        }
    }

    public final void o(CharSequence charSequence) {
        setQuery(charSequence);
    }

    @Override // xk2
    public final void onActionViewCollapsed() {
        SearchAutoComplete searchAutoComplete = this.J;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.s0 = "";
        clearFocus();
        v(true);
        searchAutoComplete.setImeOptions(this.u0);
        this.t0 = false;
    }

    @Override // xk2
    public final void onActionViewExpanded() {
        if (this.t0) {
            return;
        }
        this.t0 = true;
        SearchAutoComplete searchAutoComplete = this.J;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.u0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.x0);
        post(this.y0);
        super.onDetachedFromWindow();
    }

    @Override // c66, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            SearchAutoComplete searchAutoComplete = this.J;
            int[] iArr = this.V;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.W;
            getLocationInWindow(iArr2);
            int i5 = iArr[1] - iArr2[1];
            int i6 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i6;
            int height = searchAutoComplete.getHeight() + i5;
            Rect rect = this.T;
            rect.set(i6, i5, width, height);
            int i7 = rect.left;
            int i8 = rect.right;
            int i9 = i4 - i2;
            Rect rect2 = this.U;
            rect2.set(i7, 0, i8, i9);
            mw9 mw9Var = this.S;
            if (mw9Var == null) {
                mw9 mw9Var2 = new mw9(rect2, rect, searchAutoComplete);
                this.S = mw9Var2;
                setTouchDelegate(mw9Var2);
            } else {
                mw9Var.b.set(rect2);
                Rect rect3 = mw9Var.d;
                rect3.set(rect2);
                int i10 = -mw9Var.e;
                rect3.inset(i10, i10);
                mw9Var.c.set(rect);
            }
        }
    }

    @Override // c66, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.k0) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.q0;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.q0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.q0) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof lw9)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        lw9 lw9Var = (lw9) parcelable;
        super.onRestoreInstanceState(lw9Var.a);
        v(lw9Var.c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        lw9 lw9Var = new lw9(super.onSaveInstanceState());
        lw9Var.c = this.k0;
        return lw9Var;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        post(this.x0);
    }

    public final void p() {
        SearchAutoComplete searchAutoComplete = this.J;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.v0 != null) {
            getContext().startActivity(i("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void q() {
        boolean isEmpty = TextUtils.isEmpty(this.J.getText());
        int i = (!isEmpty || (this.j0 && !this.t0)) ? 0 : 8;
        ImageView imageView = this.P;
        imageView.setVisibility(i);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!isEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void r() {
        int[] iArr = this.J.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.L.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.M.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (this.p0 || !isFocusable()) {
            return false;
        }
        if (this.k0) {
            return super.requestFocus(i, rect);
        }
        boolean requestFocus = this.J.requestFocus(i, rect);
        if (requestFocus) {
            v(false);
        }
        return requestFocus;
    }

    public final void s() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = "";
        }
        boolean z = this.j0;
        SearchAutoComplete searchAutoComplete = this.J;
        if (z && (drawable = this.b0) != null) {
            int textSize = (int) (searchAutoComplete.getTextSize() * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchAutoComplete.setHint(queryHint);
    }

    public void setAppSearchData(Bundle bundle) {
        this.w0 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            l();
            return;
        }
        v(false);
        SearchAutoComplete searchAutoComplete = this.J;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.i0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        v(z);
        s();
    }

    public void setImeOptions(int i) {
        this.J.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.J.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.q0 = i;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.h0 = onFocusChangeListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.i0 = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.n0 = charSequence;
        s();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.o0 = z;
        b43 b43Var = this.l0;
        if (b43Var instanceof zcb) {
            ((zcb) b43Var).J = z ? (byte) 2 : (byte) 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        if (getContext().getPackageManager().resolveActivity(r0, 65536) != null) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.v0 = searchableInfo;
        Intent intent = null;
        boolean z = true;
        SearchAutoComplete searchAutoComplete = this.J;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.v0.getImeOptions());
            int inputType = this.v0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.v0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            b43 b43Var = this.l0;
            if (b43Var != null) {
                b43Var.b(null);
            }
            if (this.v0.getSuggestAuthority() != null) {
                zcb zcbVar = new zcb(getContext(), this, this.v0, this.z0);
                this.l0 = zcbVar;
                searchAutoComplete.setAdapter(zcbVar);
                ((zcb) this.l0).J = this.o0 ? (byte) 2 : (byte) 1;
            }
            s();
        }
        SearchableInfo searchableInfo2 = this.v0;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.v0.getVoiceSearchLaunchWebSearch()) {
                intent = this.e0;
            } else if (this.v0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f0;
            }
            if (intent != null) {
            }
        }
        z = false;
        this.r0 = z;
        if (z) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        v(this.k0);
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.m0 = z;
        v(this.k0);
    }

    public void setSuggestionsAdapter(b43 b43Var) {
        this.l0 = b43Var;
        this.J.setAdapter(b43Var);
    }

    public final void t() {
        this.M.setVisibility(((this.m0 || this.r0) && !this.k0 && (this.O.getVisibility() == 0 || this.Q.getVisibility() == 0)) ? 0 : 8);
    }

    public final void u(boolean z) {
        boolean z2 = this.m0;
        this.O.setVisibility((!z2 || !(z2 || this.r0) || this.k0 || !hasFocus() || (!z && this.r0)) ? 8 : 0);
    }

    public final void v(boolean z) {
        this.k0 = z;
        int i = 8;
        int i2 = z ? 0 : 8;
        boolean isEmpty = TextUtils.isEmpty(this.J.getText());
        this.N.setVisibility(i2);
        u(!isEmpty);
        this.K.setVisibility(z ? 8 : 0);
        ImageView imageView = this.a0;
        imageView.setVisibility((imageView.getDrawable() == null || this.j0) ? 8 : 0);
        q();
        if (this.r0 && !this.k0 && isEmpty) {
            this.O.setVisibility(8);
            i = 0;
        }
        this.Q.setVisibility(i);
        t();
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class SearchAutoComplete extends yp {
        public int e;
        public SearchView f;
        public boolean h;
        public final d n;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.n = new d(this);
            this.e = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i < 960 || i2 < 720 || configuration.orientation != 2) {
                return i < 600 ? (i < 640 || i2 < 480) ? jq7.p2 : jq7.V2 : jq7.V2;
            }
            return 256;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            wh7 wh7Var = SearchView.A0;
            wh7Var.getClass();
            wh7.a();
            Method method = wh7Var.c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.e <= 0 || super.enoughToFilter();
        }

        @Override // yp, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.h) {
                d dVar = this.n;
                removeCallbacks(dVar);
                post(dVar);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            SearchView searchView = this.f;
            searchView.v(searchView.k0);
            searchView.post(searchView.x0);
            if (searchView.J.hasFocus()) {
                searchView.k();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.f.hasFocus() && getVisibility() == 0) {
                this.h = true;
                Context context = getContext();
                wh7 wh7Var = SearchView.A0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        public void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            d dVar = this.n;
            if (!z) {
                this.h = false;
                removeCallbacks(dVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.h = true;
                    return;
                }
                this.h = false;
                removeCallbacks(dVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.e = i;
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }
    }

    public void setOnCloseListener(iw9 iw9Var) {
    }

    public void setOnQueryTextListener(jw9 jw9Var) {
    }

    public void setOnSuggestionListener(kw9 kw9Var) {
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context) {
        this(context, null);
    }
}
