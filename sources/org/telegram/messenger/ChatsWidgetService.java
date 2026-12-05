package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        ci2 ci2Var = new ci2();
        ci2Var.a = new ArrayList();
        ci2Var.g = new lm6();
        ci2Var.h = new lm6();
        ci2Var.b = applicationContext;
        lvb.S(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        ci2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            ci2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        ci2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || ci2Var.d == null;
        return ci2Var;
    }
}
