package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class DelimiterMappingNotFoundException extends JMathTeXException {
    private static final long serialVersionUID = 273456491396361682L;

    public DelimiterMappingNotFoundException(char c) {
        super("No mapping found for the character '" + c + "'! Insert a <Map>-element in 'TeXFormulaSettings.xml'.");
    }
}
