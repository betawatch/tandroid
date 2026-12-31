// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class nyg {
    public static final sa4 a;
    public static final sa4[] b;

    static {
        sa4 sa4Var = new sa4("wallet", 1L);
        sa4 sa4Var2 = new sa4("wallet_biometric_auth_keys", 1L);
        sa4 sa4Var3 = new sa4("wallet_payment_dynamic_update", 2L);
        a = sa4Var3;
        b = new sa4[]{sa4Var, sa4Var2, sa4Var3, new sa4("wallet_1p_initialize_buyflow", 1L), new sa4("wallet_warm_up_ui_process", 1L), new sa4("wallet_get_setup_wizard_intent", 4L), new sa4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
